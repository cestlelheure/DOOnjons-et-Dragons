package ihm;

import jeu.Action;
import jeu.Partie;
import maitredujeu.MaitreDuJeu;
import personnage.Joueur;
import personnage.classe.Classe;
import personnage.race.Race;

import java.util.Scanner;
import java.util.List;

public class InterfaceConsole {
    private Scanner scanner;
    private Partie partie;

    public InterfaceConsole(Partie partie) {
        this.partie = partie;
        this.scanner = new Scanner(System.in);
    }

    public void demarrer(){
        MaitreDuJeu maitreDuJeu = creerMaitreDuJeu();
        List<Joueur> joueurs = creerJoueur();
        partie = new Partie(joueurs, maitreDuJeu);
    }

    public List<Joueur> creerJoueur(){
        System.out.println("Entrez le nombre de joueurs : ");
        int nombreJoueurs = scanner.nextInt();
        for(int i = 0; i < nombreJoueurs; i++){
            System.out.println("Entrez le nom du joueur " + (i+1) + " : ");
            String nom = scanner.nextLine();
            System.out.println("Entrez la race de " + nom + " : ");
            Race race = Race.fromString(scanner.nextLine());
            System.out.println("Entrez la classe de " + nom + " : ");
            Classe classe = Classe.fromString(scanner.nextLine());
        }
        return partie.getJoueurs();
    }

    public MaitreDuJeu creerMaitreDuJeu(){
        System.out.println("Entrez le nom du Maitre du Jeu : ");
        String nom = scanner.nextLine();
        return new MaitreDuJeu(nom);
    }

    public String afficherEtatDonjon(){

    }

    public Action recupererAction(){

    }

    public void afficherResultat(){

    }
}
