package equipement;

import personnage.Joueur;

public abstract class Armure implements Equipement
{
    private String nom;
    private int classeArmure;
    private Boolean estArmureLourde;

    public Armure(String nom, int classeArmure, Boolean estArmureLourde)
    {
        this.nom = nom;
        this.classeArmure = classeArmure;
        this.estArmureLourde = estArmureLourde;
    }

    public int getClasseArmure()
    {
        return classeArmure;
    }

    @Override
    public TypeEquipement getType()
    {
        return TypeEquipement.ARMURE;
    }

    public Boolean estArmureLourde()
    {
        return estArmureLourde;
    }

    @Override
    public void appliquerEffet(Joueur joueur)
    {
        if (estArmureLourde())
        {

        }
    }
    @Override
    public void retirerEffet(Joueur joueur)
    {
        if (estArmureLourde())
        {

        }
    }

    @Override
    public String getNom()
    {
        return nom;
    }
}
