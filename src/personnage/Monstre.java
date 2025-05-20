package personnage;

import equipement.Arme;
import equipement.Equipement;
import equipement.TypeEquipement;
import jeu.Des;

public class Monstre extends Personnage{
    private String espece;
    private int numero;
    private int portee;
    private int degats;

    public Monstre(String espece, int numero, int PV, int force, int dexterite, int vitesse, int initiative, int portee, int degats, int classeArmure) {
        super();
        this.espece = espece;
        this.numero = numero;
        this.portee = portee;
        this.degats = degats;
        this.classeArmure = classeArmure;

        this.PV = PV;
        this.force = force;
        this.dexterite = dexterite;
        this.vitesse = vitesse;
        this.initiative = initiative;
        ;
    }

    public int attaquer(Personnage cible) {
        if(this.getPosition().distanceDe(cible.getPosition()) > this.getPortee()){
            return 0;
        }
        int degats = Des.lancer1D20();
        if(estMelee()){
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

    @Override
    public int getClasseArmure() {
        return this.classeArmure;
    }

    public int getPortee(){
        return this.portee;
    }

    public String getEspece(){
        return this.espece;
    }

    public int getNumero(){
        return this.numero;
    }

    public boolean estMelee() {
        if(this.getForce() == 0){
            return false;
        }
        return true;
    }
}
