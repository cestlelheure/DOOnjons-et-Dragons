package Personnage;

import jeu.Position;

public abstract class Personnage
{
    protected String nom;
    protected int PV;
    protected int force;
    protected int dexterite;
    protected int vitesse;
    protected int initiative;

    public int attaquer(Personnage cible)
    {
        //A COMPLETERRRRRRR
        return 0;
    }

    public void recevoirDegats(int degats)
    {
        this.PV -= degats;
    }

    public void seDeplacer(int distance)
    {
        //A COMPLETERRRRRRR
    }

    public Boolean estVivant()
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
}
