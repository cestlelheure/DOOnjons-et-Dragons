package personnage;

import personnage.classe.Classe;
import equipement.Equipement;
import equipement.TypeEquipement;
import equipement.Arme;
import jeu.Position;
import personnage.race.Race;
import jeu.Des;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe représentant un joueur dans le jeu
 */
public class Joueur extends Personnage {
    private Race race;
    private Classe classe;
    protected List<Equipement> inventaire;
    private Map<TypeEquipement, Equipement> equipementPorte;
    private Position position;

    /**
     * Crée un nouveau joueur avec une race et une classe données
     * @param nom Nom du joueur
     * @param race Race du joueur
     * @param classe Classe du joueur
     */
    public Joueur(String nom, Race race, Classe classe) {
        super(); // Appel au constructeur de la classe parente
        this.nom = nom;
        this.race = race;
        this.classe = classe;
        this.inventaire = new ArrayList<>();
        this.equipementPorte = new HashMap<>();

        // Initialisation des attributs de base
        this.PV = classe.getPointsDeVieBase();
        this.force = Des.lancer4D4(); // Valeurs par défaut, à ajuster selon le système
        this.dexterite = Des.lancer4D4();
        this.vitesse = Des.lancer4D4();
        this.initiative = Des.lancer4D4();

        // Application des bonus raciaux
        race.appliquerBonus(this);

        // Ajout de l'équipement initial à l'inventaire
        List<Equipement> equipementInitial = classe.initialiserEquipement(this);
        for (Equipement equipement : equipementInitial) {
            this.ramasserEquipement(equipement);
        }
    }

    /**
     * Équipe un équipement au joueur
     * @param equipement L'équipement à porter
     */
    public void equiper(Equipement equipement) {
        // Si un équipement du même type est déjà porté, on le retire d'abord
        TypeEquipement type = equipement.getType();
        if (equipementPorte.containsKey(type)) {
            Equipement ancien = equipementPorte.get(type);
            ancien.retirerEffet(this);
        }

        // On équipe le nouvel équipement
        equipementPorte.put(type, equipement);
        equipement.appliquerEffet(this);
    }

    /**
     * Ramasse un équipement et l'ajoute à l'inventaire
     * @param equipement L'équipement à ramasser
     */
    public void ramasserEquipement(Equipement equipement) {
        inventaire.add(equipement);
    }

    /**
     * Attaque une cible
     * @param cible La cible de l'attaque
     * @return Les dégâts infligés
     */
    @Override
    public int attaquer(Personnage cible) {
        // Vérifier si le joueur a une arme équipée
        Equipement arme = equipementPorte.getOrDefault(TypeEquipement.ARME, null);

        // Jet d'attaque
        int jetAttaque = lancerJetAttaque();

        // Si le jet d'attaque est suffisant (supérieur à la classe d'armure de la cible)
        if (cible instanceof Joueur && jetAttaque >= ((Joueur) cible).getClasseArmure()) {
            // Calculer les dégâts
            int degats = 0;
            if (arme != null && arme instanceof Arme) {
                degats = lancerJetDegats((Arme) arme);
            } else {
                // Attaque à mains nues
                degats = 1 + getModificateurForce();
            }

            // La cible reçoit les dégâts
            cible.recevoirDegats(degats);
            return degats;
        } else if (cible instanceof Monstre && jetAttaque >= ((Monstre) cible).getClasseArmure()) {
            // Calculer les dégâts
            int degats = 0;
            if (arme != null && arme instanceof Arme) {
                degats = lancerJetDegats((Arme) arme);
            } else {
                // Attaque à mains nues
                degats = 1 + getModificateurForce();
            }

            // La cible reçoit les dégâts
            cible.recevoirDegats(degats);
            return degats;
        }

        // L'attaque a échoué
        return 0;
    }

    /**
     * Lance un jet d'attaque
     * @return Le résultat du jet d'attaque
     */
    public int lancerJetAttaque() {
        // D20 + modificateur de force ou dextérité selon l'arme
        int D20 = (int) (Math.random() * 20) + 1; // Simuler un lancer de D20

        // Déterminer quel modificateur utiliser (force ou dextérité)
        Equipement arme = equipementPorte.getOrDefault(TypeEquipement.ARME, null);
        int modificateur;

        if (arme != null && arme instanceof Arme && ((Arme) arme).estArmeDistance()) {
            // Arme à distance : utiliser la dextérité
            modificateur = getModificateurDexterite();
        } else {
            // Arme de mêlée ou pas d'arme : utiliser la force
            modificateur = getModificateurForce();
        }

        return D20 + modificateur;
    }

    /**
     * Lance un jet de dégâts avec une arme donnée
     * @param arme L'arme utilisée pour l'attaque
     * @return Les dégâts infligés
     */
    public int lancerJetDegats(Arme arme) {
        // Interpréter la chaîne de dégâts (ex: "1d8" ou "2d6")
        String degats = arme.getDegats();

        // Simplification : supposons un format standard comme "XdY" où X est le nombre de dés et Y le nombre de faces
        String[] parts = degats.split("d");
        int nombreDes = Integer.parseInt(parts[0]);
        int nombreFaces = Integer.parseInt(parts[1]);

        // Lancer les dés
        int total = 0;
        for (int i = 0; i < nombreDes; i++) {
            total += (int) (Math.random() * nombreFaces) + 1;
        }

        // Ajouter le modificateur approprié
        if (arme.estArmeDistance()) {
            total += getModificateurDexterite();
        } else {
            total += getModificateurForce();
        }

        return total;
    }

    /**
     * Calcule le modificateur de force
     * @return Le modificateur de force
     */
    private int getModificateurForce() {
        return (this.force - 10) / 2;
    }

    /**
     * Calcule le modificateur de dextérité
     * @return Le modificateur de dextérité
     */
    private int getModificateurDexterite() {
        return (this.dexterite - 10) / 2;
    }

    /**
     * Récupère la classe d'armure du joueur
     * @return La classe d'armure
     */
    public int getClasseArmure() {
        int classeArmure = 10 + getModificateurDexterite(); // Base : 10 + mod DEX

        // Ajout de la CA de l'armure si présente
        Equipement armure = equipementPorte.getOrDefault(TypeEquipement.ARMURE, null);
        if (armure != null) {
            // Simuler un accès à la méthode getClasseArmure() d'une armure
            // TODO: Implémenter correctement selon la structure d'Armure
        }

        return classeArmure;
    }

    /**
     * Récupère l'inventaire du joueur
     * @return La liste des équipements dans l'inventaire
     */
    public List<Equipement> getInventaire() {
        return new ArrayList<>(inventaire);
    }

    /**
     * Récupère l'équipement porté par le joueur
     * @return La map des équipements portés par type
     */
    public Map<TypeEquipement, Equipement> getEquipementPorte() {
        return new HashMap<>(equipementPorte);
    }

    /**
     * Récupère la force du joueur
     * @return La force
     */
    @Override
    public int getForce() {
        return this.force;
    }

    /**
     * Définit la force du joueur
     * @param force La nouvelle valeur de force
     */
    public void setForce(Integer force) {
        this.force = force;
    }

    /**
     * Récupère la dextérité du joueur
     * @return La dextérité
     */
    @Override
    public int getDexterite() {
        return this.dexterite;
    }

    /**
     * Définit la dextérité du joueur
     * @param dexterite La nouvelle valeur de dextérité
     */
    public void setDexterite(Integer dexterite) {
        this.dexterite = dexterite;
    }

    /**
     * Récupère la vitesse du joueur
     * @return La vitesse
     */
    @Override
    public int getVitesse() {
        return this.vitesse;
    }

    /**
     * Définit la vitesse du joueur
     * @param vitesse La nouvelle valeur de vitesse
     */
    public void setVitesse(Integer vitesse) {
        this.vitesse = vitesse;
    }

    /**
     * Récupère l'initiative du joueur
     * @return L'initiative
     */
    @Override
    public int getInitiative() {
        return this.initiative;
    }

    /**
     * Définit l'initiative du joueur
     * @param initiative La nouvelle valeur d'initiative
     */
    public void setInitiative(Integer initiative) {
        this.initiative = initiative;
    }

    /**
     * Récupère les points de vie du joueur
     * @return Les points de vie
     */
    public int getPV() {
        return this.PV;
    }

    /**
     * Définit les points de vie du joueur
     * @param pv Les nouveaux points de vie
     */
    public void setPV(Integer pv) {
        this.PV = pv;
    }
}