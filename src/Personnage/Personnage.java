package personnage;

import jeu.Position;

public abstract class Personnage
{
    private String nom;
    private int PV;
    private int force;
    private int dexterite;
    private int vitesse;
    private int initiative;

    public int attaquer(Personnage cible)
    {
        //A COMPLETERRRRRRR
        return 0;
    }

    public void subirDegats(int degats)
    {
        this.PV -= degats;
    }

    public void seDeplacer(int distance)
    {
        //A COMPLETERRRRRRR
    }

    public Boolean estVivant()
    {
        return PV > 0;
    }

    public int getInitiative()
    {
        return initiative;
    }

    public int getVitesse()
    {
        return vitesse;
    }

    public int getForce()
    {
        return force;
    }

    public int getDexterite()
    {
        return dexterite;
    }

    public Position getPosition()
    {
        return position;
    }

    public void setPosition(Position position)
    {
        this.position = position;
    }

    public String getNom()
    {
        return nom;
    }
}
