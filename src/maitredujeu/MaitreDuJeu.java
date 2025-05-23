package maitredujeu;

import jeu.Donjon;
import personnage.Joueur;
import personnage.Monstre;
import personnage.Personnage;

import java.util.List;

public class MaitreDuJeu {
    private final String nom;

    public MaitreDuJeu(String nom)
    {
        this.nom = nom;
    }

    public Donjon creerDonjon()
    {
        // A COMPLETER
        return new Donjon("");
    }

    public Monstre creerMonstre(String espece, int numero, int PV, int force, int dexterite, int vitesse, int initiative, int portee, int degats, int classeArmure)
    {
        // A COMPLETER
        return new Monstre(espece, numero, PV, force, dexterite, vitesse, initiative, portee, degats, classeArmure);
    }

    public void positionnerPersonnages(Donjon donjon, List<Personnage> personnage)
    {
        // A COMPLETER
    }

    public void positionnerEquipement(Donjon donjon)
    {
        // A COMPLETER
    }

    public void ajouterObstacle(Donjon donjon)
    {
        // A COMPLETER
    }

    public void infligerDegats(Personnage personnage)
    {
        // A COMPLETER
    }


    public String presenterContexte(Donjon donjon)
    {
        // A COMPLETER
        return "";
    }

    public String getNom()
    {
        return nom;
    }
}
