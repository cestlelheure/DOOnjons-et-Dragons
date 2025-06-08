package equipement;

import personnage.Joueur;

public abstract class Arme implements Equipement
{
    protected String nom;
    protected String degats;
    protected int portee;
    protected Boolean estArmeDeGuerre;
    protected Boolean estArmeDistance;
    protected String type = "Arme";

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
    public String getType()
    {
        return type;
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
            joueur.setVitesse(joueur.getVitesse() - 2);
            joueur.setForce(joueur.getForce() + 4);
        }
    }

    @Override
    public void retirerEffet(Joueur joueur)
    {
        if (estArmeDeGuerre())
        {
            joueur.setVitesse(joueur.getVitesse() + 2);
            joueur.setForce(joueur.getForce() - 4);
        }
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public String getStats()
    {
        return getDegats() + ", " + getPortee();
    }
}
