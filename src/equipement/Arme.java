package equipement;

import personnage.Joueur;

public abstract class Arme implements Equipement
{
    private String nom;
    private String degats;
    private int portee;
    private Boolean estArmeDeGuerre;
    private Boolean estArmeDistance;

    public Arme(String nom, String degats, int portee)
    {
        this.nom = nom;
        this.degats = degats;
        this.portee = portee;
        estArmeDeGuerre = false;
        estArmeDistance = false;
    }

    public String getDegats()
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

    public Boolean estArmeDeGuerre()
    {
        return estArmeDeGuerre;
    }

    public Boolean estArmeDistance()
    {
        return estArmeDistance;
    }

    @Override
    public void appliquerEffet(Joueur joueur)
    {
        if (estArmeDeGuerre())
        {

        }
    }

    @Override
    public void retirerEffet(Joueur joueur)
    {
        if (estArmeDeGuerre())
        {

        }
    }

    @Override
    public String getNom() {
        return nom;
    }
}
