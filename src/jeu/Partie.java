package jeu;

import maitredujeu.MaitreDuJeu;
import personnage.Joueur;
import personnage.classe.Classe;

import java.util.List;

public class Partie
{
    private List<Joueur> joueurs;
    private MaitreDuJeu maitreDuJeu;
    private List<Donjon> donjons;
    private int donjonCourant;
    private boolean estTerminee;
    private boolean victoire;

    public Partie (List<Joueur> joueurs, MaitreDuJeu maitreDuJeu,)
    {
        this.joueurs = joueurs;
        this.maitreDuJeu = maitreDuJeu;
    }

    public Joueur creerPersonage(String nom, String race, Classe classe)
    {
        Joueur joueur = new Joueur(nom, race, classe);
        joueurs.add(joueur);
        return joueur;
    }
}
