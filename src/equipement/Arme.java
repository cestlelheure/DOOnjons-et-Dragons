package equipement;

import personnage.Joueur;

public abstract class Arme implements Equipement
{
    protected String nom;
    protected int degats;
    protected int portee;
    protected Boolean estArmeDeGuerre;
    protected Boolean estArmeDistance;

    public Arme(String nom, int degats, int portee)
    {
        this.nom = nom;
        this.degats = degats;
        this.portee = portee;
        estArmeDeGuerre = false;
        estArmeDistance = false;
    }

    public int getDegats()
    {
        return degats;
    }

    public int getPortee()
    {
        return portee;
    }

    @Override
    public TypeEquipement getType()
    {
        return TypeEquipement.ARME;
    }

    public boolean estArmeDeGuerre()
    {
        return estArmeDeGuerre;
    }

    public boolean estArmeDistance()
    {
        return estArmeDistance;
    }

    @Override
    public void appliquerEffet(Joueur joueur)
    {
        if (estArmeDeGuerre())
        {
            joueur.vitesse -= 2;
            joueur.force += 4;
        }
    }

    @Override
    public void retirerEffet(Joueur joueur)
    {
        if (estArmeDeGuerre())
        {
            joueur.vitesse += 2;
            joueur.force -= 4;
        }
    }

    @Override
    public String getNom() {
        return nom;
    }
}
