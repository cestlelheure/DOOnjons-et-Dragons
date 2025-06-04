
import equipement.*;
import personnage.*;
import ihm.InterfaceConsole;
import jeu.*;
import maitredujeu.MaitreDuJeu;
import personnage.race.*;
import personnage.classe.*;

import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        // Lancer le jeu
        lancerJeu();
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