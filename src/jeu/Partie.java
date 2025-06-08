package jeu;

import maitredujeu.MaitreDuJeu;
import personnage.Joueur;
import personnage.Monstre;
import personnage.Personnage;
import personnage.classe.Classe;
import personnage.race.Race;

import java.util.ArrayList;
import java.util.List;

public class Partie
{
    private List<Joueur> joueurs;
    private List<Personnage> personnages = new ArrayList<>();
    private MaitreDuJeu maitreDuJeu;
    private List<Donjon> donjons;
    private int donjonCourant;
    private boolean estTerminee;
    private boolean victoire;

    public Partie (List<Joueur> joueurs, MaitreDuJeu maitreDuJeu)
    {
        this.joueurs = joueurs;
        this.maitreDuJeu = maitreDuJeu;
        this.donjons = new ArrayList<>();
        this.donjonCourant = 0;
        this.estTerminee = false;
        this.victoire = false;
    }

    public Joueur creerJoueur(String nom, Race race, Classe classe)
    {
        Joueur joueur = new Joueur(nom, race, classe);
        joueurs.add(joueur);
        personnages.add(joueur);
        return joueur;
    }

    public Monstre creerMonstre(String espece, int numero, int PV, int force, int dexterite, int vitesse, int initiative, int portee, int degats, int classeArmure)
    {
        Monstre monstre = new Monstre(espece, numero, PV, force, dexterite, vitesse, initiative, portee, degats, classeArmure);
        personnages.add(monstre);
        getDonjonCourant().getMonstres().add(monstre);
        return monstre;
    }

    public void passerAuDonjonSuivant()
    {
        if (donjonCourant < donjons.size() - 1) {
            donjonCourant++;
            Donjon prochainDonjon = donjons.get(donjonCourant);
            prochainDonjon.preparerDonjon();
        } else {
            estTerminee = true;
            System.out.println("Tous les donjons ont été complétés !");
        }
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

    public List<Donjon> getDonjons() {
        return donjons;
    }
}
