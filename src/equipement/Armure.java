package equipement;

import personnage.Joueur;

public abstract class Armure implements Equipement
{
    private final String nom;
    private final int classeArmure;
    private final boolean estArmureLourde;
    private final String type = "Armure";

    public Armure(String nom, int classeArmure, Boolean estArmureLourde)
    {
        this.nom = nom;
        this.classeArmure = classeArmure;
        this.estArmureLourde = estArmureLourde;
    }

    @Override
    public String getStats()
    {
        if(estArmureLourde)
        {
            return getClasseArmure() + ", lourde";
        }
        else
        {
            return getClasseArmure() + ", légère";
        }
    }

    public int getClasseArmure()
    {
        return classeArmure;
    }

    @Override
    public String getType()
    {
        return type;
    }

    public boolean estArmureLourde()
    {
        return estArmureLourde;
    }

    @Override
    public void appliquerEffet(Joueur joueur)
    {
        if (estArmureLourde())
        {
<<<<<<< HEAD
            joueur.setVitesse(-4);
=======
            joueur.setVitesse(joueur.getVitesse() - 4);
>>>>>>> 3cf16f2b6554190b7d7149d843e2e2929fbec206
        }
    }

    @Override
    public void retirerEffet(Joueur joueur)
    {
        if (estArmureLourde())
        {
<<<<<<< HEAD
            joueur.setVitesse(4);
=======
            joueur.setVitesse(joueur.getVitesse() + 4);
>>>>>>> 3cf16f2b6554190b7d7149d843e2e2929fbec206
        }
    }

    @Override
    public String getNom()
    {
        return nom;
    }
}
