package personnage;

import equipement.Armure;
import equipement.Equipement;
import equipement.TypeEquipement;
import jeu.Position;

import java.util.Map;

public abstract class Personnage
{
    public String nom;
    public int PV;
    public int force;
    public int dexterite;
    public int vitesse;
    public int initiative;
    public Position position;
    public int classeArmure;

    public void recevoirDegats(int degats)
    {
        this.PV -= degats;
    }

    public void seDeplacer(int distance)
    {
        //A COMPLETERRRRRRR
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
}
