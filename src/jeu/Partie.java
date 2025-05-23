package jeu;

import maitredujeu.MaitreDuJeu;
import personnage.Joueur;
import personnage.Personnage;
import personnage.classe.Classe;
import personnage.race.Race;

import java.util.List;

public class Partie
{
    private List<Joueur> joueurs;
    private List<Personnage> personnages;
    private MaitreDuJeu maitreDuJeu;
    private List<Donjon> donjons;
    private int donjonCourant;
    private boolean estTerminee;
    private boolean victoire;

    public Partie (List<Joueur> joueurs, MaitreDuJeu maitreDuJeu)
    {
        this.joueurs = joueurs;
        this.maitreDuJeu = maitreDuJeu;
    }

    public Joueur creerJoueur(String nom, Race race, Classe classe)
    {
        Joueur joueur = new Joueur(nom, race, classe);
        joueurs.add(joueur);
        return joueur;
    }


    public void passerAuDonjonSuivant()
    {
        // A COMPLETER
    }

    public boolean estTerminee()
    {
        return estTerminee;
    }

    public boolean estVictoire()
    {
        return victoire;
    }

    public Donjon getDonjonCourant()
    {
        return donjons.get(donjonCourant);
    }

    public List<Joueur> getJoueurs() {
        return joueurs;
    }

    public MaitreDuJeu getMaitreDuJeu() {
        return maitreDuJeu;
    }

    public List<Personnage> getPersonnages() {
        return personnages;
    }

}
