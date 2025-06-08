package personnage;

import jeu.Position;

public abstract class Personnage
{
    private String nom;
    private int PV;
    private int PVMax;
    private int force;
    private int dexterite;
    private int vitesse;
    private int initiative;
    private Position position;
    private int classeArmure;

    public void recevoirDegats(int degats)
    {
        this.PV -= degats;
    }

    public void seDeplacer(Position caseDestination)
    {
        if(this.position.distanceDe(caseDestination) <= this.vitesse / 3)
        {
            this.position = caseDestination;
        }
        else
        {
            System.out.println("Déplacement impossible, distance trop grande.");
        }
    }

    public boolean estVivant()
    {
        return this.PV > 0;
    }

    public int getInitiative()
    {
        return this.initiative;
    }

    public int getVitesse()
    {
        return this.vitesse;
    }

    public int getForce()
    {
        return this.force;
    }

    public int getDexterite()
    {
        return this.dexterite;
    }

    public Position getPosition()
    {
        return this.position;
    }

    public void setPosition(Position position)
    {
        this.position = position;
    }

    public String getNom()
    {
        return this.nom;
    }

    public int getClasseArmure() {
        return this.classeArmure;
    }

    public int getPV()
    {
        return this.PV;
    }

    public int getPVMax()
    {
        return this.PVMax;
    }

    public void setClasseArmure(int classeArmure) {
        this.classeArmure = classeArmure;
    }

    public void setDexterite(int dexterite) {
        this.dexterite = dexterite;
    }

    public void setPV(int PV){
        this.PV += PV;
    }

    public void setNom(String nom){
        this.nom = nom;
    }

    public void setPVMax(int PVMax) {
        this.PVMax = PVMax;
    }

    public void setForce(int force) {
        this.force = force;
    }

    public void setInitiative(int initiative) {
        this.initiative = initiative;
    }

    public void setVitesse(int vitesse) {
        this.vitesse = vitesse;
    }

}

