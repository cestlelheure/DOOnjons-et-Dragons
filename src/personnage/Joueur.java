package personnage;

import personnage.classe.Classe;
import equipement.*;
import jeu.Position;
import personnage.race.Race;
import jeu.Des;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Joueur extends Personnage {
    private Race race;
    private Classe classe;
    protected List<Equipement> inventaire;
    private Map<TypeEquipement, Equipement> equipementPorte;
    private Position position;

    public Joueur(String nom, Race race, Classe classe) {
        super();
        this.nom = nom;
        this.race = race;
        this.classe = classe;
        this.inventaire = new ArrayList<>();
        this.equipementPorte = new HashMap<>();

        this.PV = classe.getPointsDeVieBase();
        this.force = Des.lancer4D4();
        this.dexterite = Des.lancer4D4();
        this.vitesse = Des.lancer4D4();
        this.initiative = Des.lancer4D4();

        race.appliquerBonus(this);

        List<Equipement> equipementInitial = classe.initialiserEquipement(this);
        for (Equipement equipement : equipementInitial) {
            this.ramasserEquipement(equipement);
        }
    }

    public void equiper(Equipement equipement) {
        TypeEquipement type = equipement.getType();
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
        for (Map.Entry<TypeEquipement, Equipement> entry : equipementPorte.entrySet()) {
            TypeEquipement type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type == TypeEquipement.ARME && equipement instanceof Arme) {
                Arme arme = (Arme) equipement;
                boolean estDistance = arme.estArmeDistance(); // ou un autre type selon ton modèle
                return estDistance;
            }
        }
        return false;
    }

    public List<Equipement> getInventaire() {
        return new ArrayList<>(inventaire);
    }

    public Map<TypeEquipement, Equipement> getEquipementPorte() {
        return new HashMap<>(equipementPorte);
    }

    @Override
    public int getForce() {
        return this.force;
    }

    public void setForce(Integer force) {
        this.force = force;
    }

    @Override
    public int getDexterite() {
        return this.dexterite;
    }

    public void setDexterite(Integer dexterite) {
        this.dexterite = dexterite;
    }

    @Override
    public int getVitesse() {
        return this.vitesse;
    }

    public void setVitesse(Integer vitesse) {
        this.vitesse = vitesse;
    }

    @Override
    public int getInitiative() {
        return this.initiative;
    }

    public void setInitiative(Integer initiative) {
        this.initiative = initiative;
    }

    public int getPV() {
        return this.PV;
    }

    public void setPV(Integer pv) {
        this.PV = pv;
    }

    public int getPortee(){
        for (Map.Entry<TypeEquipement, Equipement> entry : equipementPorte.entrySet()) {
            TypeEquipement type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type == TypeEquipement.ARME && equipement instanceof Arme) {
                Arme arme = (Arme) equipement;
                int portee = arme.getPortee(); // ou un autre type selon ton modèle
                return portee;
            }
        }
        return 0;
    }

    @Override
    public int getClasseArmure() {
        for (Map.Entry<TypeEquipement, Equipement> entry : equipementPorte.entrySet()) {
            TypeEquipement type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type == TypeEquipement.ARMURE && equipement instanceof Armure) {
                Armure armure = (Armure) equipement;
                int classeArmure = armure.getClasseArmure(); // ou un autre type selon ton modèle
                return classeArmure;

            }
        }
        return 0;
    }

}