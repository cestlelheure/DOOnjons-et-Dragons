package personnage;

import personnage.classe.Classe;
import equipement.*;
import jeu.Position;
import personnage.race.Race;
import jeu.Des;
import sort.Sort;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Joueur extends Personnage {
    private final Race race;
    private final Classe classe;
    private List<Equipement> inventaire;
    private Map<String, Equipement> equipementPorte;
    private Position position;
    private List<Sort> m_sortsConnus;

    public Joueur(String nom, Race race, Classe classe) {
        super();
        this.nom = nom;
        this.race = race;
        this.classe = classe;
        this.inventaire = new ArrayList<>();
        this.equipementPorte = new HashMap<>();

        this.PV = classe.getPointsDeVieBase();
        this.PVMax = classe.getPointsDeVieBase();
        this.force = Des.lancer4D4() + 3;
        this.dexterite = Des.lancer4D4() + 3;
        this.vitesse = Des.lancer4D4() + 3;
        this.initiative = Des.lancer4D4() + 3;
        race.appliquerBonus(this);
        classe.initialiserEquipement(this);
    }

    public void equiper(Equipement equipement) {
        String type = equipement.getType();
        if (equipementPorte.containsKey(type)) {
            Equipement ancien = equipementPorte.get(type);
            ancien.retirerEffet(this);
        }

        // On équipe le nouvel équipement
        equipementPorte.put(type, equipement);
        equipement.appliquerEffet(this);
    }

    public void ramasserEquipement(Equipement equipement) {
        inventaire.add(equipement);
    }

    public int attaquer(Monstre cible) {
        if(this.getPosition().distanceDe(cible.getPosition()) > this.getPortee()){
            return 0;
        }
        int degats = Des.lancer1D20();
        if(estDistance()){
            degats += Des.lancer(1, this.force);
        }
        else{
            degats += Des.lancer(1, this.dexterite);
        }

        if(degats > cible.getClasseArmure()){
            degats -= cible.getClasseArmure();
        }
        else{
            degats = 0;
        }
        if(degats > cible.getClasseArmure()){
            cible.recevoirDegats(degats);
        }
        return 0;
    }

    private int getModificateurForce() {
        return (this.force - 10) / 2;
    }

    private int getModificateurDexterite() {
        return (this.dexterite - 10) / 2;
    }

    public boolean estDistance(){
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Arme") && equipement instanceof Arme arme) {
                // ou un autre type selon ton modèle
                return arme.estArmeDistance();
            }
        }
        return false;
    }

    public List<String> getInventaire() {
        List<String> noms = new ArrayList<>();
        for (Equipement e : inventaire) {
            noms.add(e.getNom() + " (" + e.getStats() + ")");
        }
        return noms;
    }

    public Map<String, Equipement> getEquipementPorte() {
        return new HashMap<>(equipementPorte);
    }

    public void setForce(Integer force) {
        this.force = force;
    }

    public void setDexterite(Integer dexterite) {
        this.dexterite = dexterite;
    }

    public void setVitesse(Integer vitesse) {
        this.vitesse = vitesse;
    }

    public void setInitiative(Integer initiative) {
        this.initiative = initiative;
    }

    public void setPV(Integer pv) {
        this.PV = pv;
    }

    public int getPortee(){
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Arme") && equipement instanceof Arme arme) {
                return arme.getPortee();
            }
        }
        return 0;
    }

    @Override
    public int getClasseArmure() {
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Armure") && equipement instanceof Armure armure) {
                return armure.getClasseArmure();
            }
        }
        return 0;
    }

    public List<Sort> getSorts() {
        if (m_sortsConnus == null) {
            m_sortsConnus = new ArrayList<>();
            classe.initialiserSorts(this);
        }
        return m_sortsConnus;
    }

    public Race getRace() {
        return this.race;
    }

    public Classe getClasse() {
        return this.classe;
    }
}