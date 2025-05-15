package Personnage;

import equipement.Armure;
import equipement.Equipement;
import equipement.TypeEquipement;
import jeu.Position;

import java.util.Map;

public abstract class Personnage
{
    protected String nom;
    protected int PV;
    protected int force;
    protected int dexterite;
    protected int vitesse;
    protected int initiative;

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
        for (Map.Entry<TypeEquipement, Equipement> entry : equipementPorte.entrySet()) {
            TypeEquipement type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type == TypeEquipement.ARMURE && equipement instanceof Armure) {
                Armure armure = (Armure) equipement;
                int classeArmure = armure.getClasseArmure(); // ou un autre type selon ton modèle
                return classeArmure;

            }
        }
        return 0;
    }
}
