package personnage;

import jeu.Des;

import java.util.Scanner;

public class Monstre extends Personnage{
    private final String m_espece;
    private final int m_numero;
    private int portee;
    private boolean estMelee;

    public Monstre(String m_espece, int m_numero, int PV, int force, int dexterite, int vitesse, int initiative, int portee, int classeArmure) {
        super();
        this.m_espece = m_espece;
        this.m_numero = m_numero;
        this.portee = portee;

        this.setNom(m_espece);
        this.setClasseArmure(classeArmure);
        this.setPV(PV);
        this.setPVMax(PV);
        this.setForce(force);
        this.setDexterite(dexterite);
        this.setVitesse(vitesse);
        this.setInitiative(initiative);
    }

    public int attaquer(Personnage cible) {
        Scanner scanner = new Scanner(System.in);
        if(this.getPosition().distanceDe(cible.getPosition()) > this.getPortee()){
            System.out.println("Le monstre " + this.getNom() + " est trop loin pour attaquer " + cible.getNom() + ".");
            return 0;
        }
        int degats = Des.lancer1D20();
        System.out.println("Le monstre " + this.getNom() + " attaque " + cible.getNom() + " et lance un dé de 20 : " + degats);
        scanner.nextLine();
        if(estMelee()){
            degats += this.getForce();
        }
        else{
            degats += this.getDexterite();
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


    public int getPortee(){
        return this.portee;
    }

    public String getM_espece(){
        return this.m_espece;
    }

    public int getNumero(){
        return this.m_numero;
    }

    public boolean estMelee() {
        if(this.getForce() == 0){
            return false;
        }
        return true;
    }
}
