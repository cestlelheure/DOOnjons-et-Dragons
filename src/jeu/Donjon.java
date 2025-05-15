package jeu;

import equipement.Equipement;
import personnage.Joueur;
import personnage.Monstre;
import personnage.Personnage;

import java.util.List;

public class Donjon {
    private Carte carte;
    private List<Monstre> monstres;
    private List<Joueur> joueurs;
    private List<Personnage> ordreJeu;
    private int personnageCourant;
    private boolean estTermine;
    private boolean victoire;
    private String description;

    public Donjon(String description)
    {
        this.description = description;
        // A COMPLETER
    }

    public void preparerDonjon()
    {
        // A COMPLETER
    }

    public void demarrerCombat()
    {
        // A COMPLETER
    }

    public void determinerOrdreInitiative()
    {
        // A COMPLETER
    }

    public Personnage tourSuivant()
    {
        // A COMPLETER
        return null;
    }

    public String executerAction(Action action)
    {
        // A COMPLETER
        return "";
    }

    public boolean estTermine()
    {
        return estTermine;
    }

    public boolean estVictoire()
    {
        return victoire;
    }

    public String getDescription()
    {
        return description;
    }

    public void ajouterMonstre(Monstre monstre, Position position)
    {
        // A COMPLETER
    }

    public void ajouterJoueur(Joueur joueur, Position position)
    {
        // A COMPLETER
    }

    public void ajouterEquipement(Equipement equipement, Position position)
    {
        // A COMPLETER
    }

    public void ajouterObstacle(Position position)
    {
        // A COMPLETER
    }

    public Personnage getPersonnageCourant()
    {
        return ordreJeu.get(personnageCourant);
    }

    public Carte getCarte()
    {
        return carte;
    }
}
