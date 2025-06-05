package ihm;

import jeu.Action;
import jeu.Des;
import jeu.Donjon;
import jeu.Partie;
import maitredujeu.MaitreDuJeu;
import personnage.Joueur;
import personnage.Personnage;
import personnage.classe.Classe;
import personnage.race.Race;

import java.util.ArrayList;
import java.util.Scanner;

public class InterfaceConsole {
    private final Scanner scanner;
    private Partie partie;

    public InterfaceConsole(Partie partie) {
        this.partie = partie;
        this.scanner = new Scanner(System.in);
    }

    public void demarrer(){
        MaitreDuJeu maitreDuJeu = creerMaitreDuJeu();
        partie = new Partie(new ArrayList<>(), maitreDuJeu);

        maitreDuJeu.setPartie(partie);
        creerJoueur();

        afficherStats();
        maitreDuJeu.MenuMJ();
        for(int i = 0; i < partie.getJoueurs().size(); i++){
            Joueur joueur = partie.getJoueurs().get(i);
            System.out.println(joueur.getNom() + " lance 1D20 pour déterminer l'initiative !");
            joueur.setInitiative(joueur.getInitiative() + Des.lancer1D20());
            System.out.println("L'initiative de " + partie.getJoueurs().get(i).getNom() + " est maintenant de : " + joueur.getInitiative());
        }
        System.out.println("L'initiative est déterminée, voici l'ordre des joueurs : ");
        this.recupererAction();
    }

    public void creerJoueur() {
        System.out.println("Entrez le nombre de joueurs (3 à 5) : ");
        int nombreJoueurs = 0;
        while (nombreJoueurs < 3 || nombreJoueurs > 5) {
            try {
                nombreJoueurs = Integer.parseInt(scanner.nextLine());
                if (nombreJoueurs < 3 || nombreJoueurs > 5) {
                    System.out.println("Veuillez entrer un nombre entre 3 et 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Veuillez entrer un nombre entier.");
            }
        }

        for (int i = 0; i < nombreJoueurs; i++) {
            System.out.print("Entrez le nom du joueur " + (i + 1) + " : ");
            String nom = scanner.nextLine().trim();
            if (nom.isEmpty()) {
                System.out.println("Le nom ne peut pas être vide.");
                i--;
                continue;
            }
            Race race = null;
            while (race == null) {
                try {
                    System.out.println("Entrez la race de " + nom + " : (Nain, Elfe, Humain, Halfelin)");
                    race = Race.fromString(scanner.nextLine().trim());
                } catch (IllegalArgumentException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }

            Classe classe = null;
            while (classe == null) {
                try {
                    System.out.println("Entrez la classe de " + nom + " : (Clerc, Guerrier, Magicien, Roublard)");
                    classe = Classe.fromString(scanner.nextLine().trim());
                } catch (IllegalArgumentException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }

            partie.creerJoueur(nom, race, classe);
            System.out.println(partie.getPersonnages().size());
        }

    }

    public void afficherStats() {
        final String RESET = "\033[0m";
        final String BOLD_RED = "\033[1;31m";
        final String WHITE = "\033[37m";

        for (int i = 0; i < partie.getPersonnages().size(); i++) {
            Joueur joueur = partie.getJoueurs().get(i);
            System.out.println(BOLD_RED + "Joueur " + (i + 1) + " : " + WHITE + joueur.getNom() + " (" + joueur.getRace().getNom() + ", " + joueur.getClasse().getNom() + ")" + RESET);
            System.out.println(BOLD_RED + "PV : " + WHITE + joueur.getPV() + " / " + joueur.getPVMax() + RESET);
            System.out.println(BOLD_RED + "Force : " + WHITE + joueur.getForce() + RESET);
            System.out.println(BOLD_RED + "Dextérité : " + WHITE + joueur.getDexterite() + RESET);
            System.out.println(BOLD_RED + "Vitesse : " + WHITE + joueur.getVitesse() + RESET);
            System.out.println(BOLD_RED + "Chance : " + WHITE + joueur.getInitiative() + RESET);
            System.out.println(BOLD_RED + "Armure : " + WHITE + joueur.getClasseArmure() + RESET);
            System.out.println(BOLD_RED + "Inventaire : " + WHITE + joueur.getInventaire() + RESET);
            System.out.println(BOLD_RED + "Équipement : " + WHITE + joueur.getEquipementPorte() + RESET);
            System.out.println(BOLD_RED + "Initiative : " + WHITE + joueur.getInitiative() + RESET);
            if (i < partie.getJoueurs().size() - 1) {
                System.out.println(BOLD_RED + "------------------------------" + RESET);
            }
        }
    }

    public MaitreDuJeu creerMaitreDuJeu(){
        System.out.println("Entrez le nom du Maitre du Jeu : ");
        String nom = scanner.nextLine();
        return new MaitreDuJeu(nom);
    }

    public void afficherEtatDonjon()
    {
        Donjon donjon = partie.getDonjonCourant();
        if (donjon == null) {
            System.out.println("Aucun donjon en cours.");
            return;
        }

        System.out.println("********************************************************************************");
        System.out.println("Donjon " + (partie.getDonjons().indexOf(donjon) + 1) + ":");
        System.out.println("Description : " + donjon.getDescription());
        System.out.println("********************************************************************************");

        System.out.println("Tour " + (donjon.getPositions().size() + 1) + ":");
        for (Personnage personnage : donjon.getOrdreJeu()) {
            System.out.print("   ");
            System.out.print(personnage.getNom().substring(0, Math.min(3, personnage.getNom().length())));
            System.out.print("   ");
            System.out.println("(" + personnage.getPV() + "/" + personnage.getPVMax() + ")");
        }

        System.out.println("-> Carte du donjon :");
        System.out.println(donjon.getCarte().afficher());

        for (Joueur joueur : partie.getJoueurs()) {
            System.out.println(joueur.getNom());
            System.out.println("  Vie : " + joueur.getPV() + "/" + joueur.getPVMax());
            System.out.println("  Equipement : " + (joueur.getEquipementPorte() != null ? joueur.getEquipementPorte() : "aucune"));
            System.out.println("  Inventaire : " + joueur.getInventaire());
            System.out.println("  Force : " + joueur.getForce());
            System.out.println("  Dextérité : " + joueur.getDexterite());
            System.out.println("  Vitesse : " + joueur.getVitesse());
        }
    }

public Action recupererAction() {
    while (true) {
        try {
            System.out.println("Entrez l'action à effectuer : ");
            System.out.println("1. Attaquer");
            System.out.println("2. Se déplacer");
            System.out.println("3. S'équiper");
            System.out.println("4. Commenter");
            String input = scanner.nextLine().trim();
            int choix = Integer.parseInt(input);
            return switch (choix) {
                case 1 -> Action.ATTAQUER;
                case 2 -> Action.DEPLACER;
                case 3 -> Action.EQUIPER;
                case 4 -> Action.COMMENTER;
                default -> throw new IllegalArgumentException("Choix invalide.");
            };
        } catch (NumberFormatException e) {
            System.out.println("Entrée invalide. Veuillez entrer un nombre entre 1 et 4.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

    public void afficherResultat(){
    }
}
