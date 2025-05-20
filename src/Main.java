<<<<<<< HEAD
import equipement.EpeeLongue;
import equipement.Equipement;
import jeu.Carte;
import jeu.Position;
import personnage.Joueur;
import personnage.Monstre;
import personnage.classe.Guerrier;
import personnage.race.Elfe;

import java.util.HashMap;
import java.util.HashSet;
=======
import equipement.*;
import personnage.*;
import ihm.InterfaceConsole;
import jeu.*;
import maitredujeu.MaitreDuJeu;

import java.util.ArrayList;
import java.util.List;

>>>>>>> d670ccf ("Début de l'interface de la console et màj de certaines classes")

public class Main {
    public static void main(String[] args) {
        // Création d'une carte
        Carte carte = new Carte(25, 25);

        // Ajout d'obstacles
        carte.ajouterObstacle(new Position(1, 1));
        carte.ajouterObstacle(new Position(3, 3));

        // Ajout d'équipements
        Equipement equipement1 = new EpeeLongue();
        carte.ajouterEquipement(new Position(2, 2), equipement1);

        // Ajout de personnages
        Joueur joueur = new Joueur("Héros", new Elfe(), new Guerrier());
        Monstre monstre = new Monstre("Dragon", 12, 3, 9, 2, 1, 4, 1, 1, 1);
        carte.placerPersonnage(new Position(0, 0), joueur);
        carte.placerPersonnage(new Position(4, 4), monstre);

        // Affichage de la carte
        System.out.println(carte.afficher());
    }

    public static void lancerJeu(){
        // Créer une instance de la partie
        Partie partie = new Partie(new ArrayList<>(), null);

        // Créer une instance de l'interface console
        InterfaceConsole interfaceConsole = new InterfaceConsole(partie);

        // Démarrer le jeu
        interfaceConsole.demarrer();
    }
}