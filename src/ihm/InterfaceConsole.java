package ihm;

import equipement.Equipement;
import jeu.*;
import maitredujeu.MaitreDuJeu;
import personnage.Joueur;
import personnage.Monstre;
import personnage.Personnage;
import personnage.classe.Classe;
import personnage.race.Race;
import sort.Sort;

import java.util.ArrayList;
import java.util.List;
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
        for(int d = 1; d < 3; d++){
            for(int i = 0; i < partie.getJoueurs().size(); i++){
                Joueur joueur = partie.getJoueurs().get(i);
                System.out.println(joueur.getNom() + " voici vos stats :");
                afficherStatsSolo(joueur);
                System.out.println("Souhaitez-vous équiper un équipement ? (O/N)");
                String reponse = scanner.nextLine();
                equiper(reponse, joueur);
            }
            System.out.println("Le Maître du Jeu pose le contexte...");
            System.out.print("Maître du Jeu - ");
            String contexte = scanner.nextLine();
            maitreDuJeu.creerDonjon(contexte);
            System.out.println("Le Maître du Jeu a créé le donjon.");
            System.out.println("Le Maître du Jeu créé les monstres...");
            initialiserMonstre();
            System.out.println("Créer un nouveau monstre ? (O/N)");
            String reponse = scanner.nextLine();
            while (reponse.equalsIgnoreCase("O")) {
                initialiserMonstre();
                System.out.println("Créer un nouveau monstre ? (O/N)");
                reponse = scanner.nextLine();
            }
            System.out.println("Le Maître du Jeu créé les dimensions du donjon...");
            maitreDuJeu.creerDimensionsDonjon();
            System.out.println("Le Maître du Jeu positionne les personnages dans le donjon...");
            maitreDuJeu.positionnerPersonnages(partie.getPersonnages());
            System.out.println("Le Maître du jeu à positionné les personnages dans le donjon.");
            System.out.println("Souhaitez vous ajouter un équipement dans le donjon ? (O/N)");
            String reponseEquipement = scanner.nextLine();
            while(reponseEquipement.equalsIgnoreCase("O")){
                partie.getDonjonCourant().getCarte().afficher();
                maitreDuJeu.positionnerEquipements();
            }
            System.out.println("Souhaitez-vous ajouter un obstacle ? (O/N)");
            String reponseObstacle = scanner.nextLine();
            while(reponseObstacle.equalsIgnoreCase("O")){
                partie.getDonjonCourant().getCarte().afficher();
                maitreDuJeu.ajouterObstacle();
            }
            for(int i = 0; i < partie.getPersonnages().size(); i++){
                Personnage personnage = partie.getPersonnages().get(i);
                System.out.println(personnage.getNom() + " lance 1D20 pour déterminer l'initiative !");
                personnage.setInitiative(personnage.getInitiative() + Des.lancer1D20());
                System.out.println("L'initiative de " + partie.getPersonnages().get(i).getNom() + " est maintenant de : " + personnage.getInitiative());
            }
            System.out.println("L'initiative est déterminée, voici l'ordre du jeu : ");
            System.out.println(partie.getDonjonCourant().getOrdreJeuString());
            System.out.println("Le jeu peut commencer !");
            while(!partie.getDonjonCourant().estTerminee()){
                int tour = 0;
                for (Personnage personnage : partie.getDonjonCourant().getOrdreJeu()) {
                    if (partie.getDonjonCourant().estTerminee()) {
                        break;
                    }
                    tour++;
                    for(int i = 0; i < 3; i++){
                        System.out.println("********************************************************************************");
                        System.out.println("Donjon " + d + ": " + partie.getDonjonCourant().getDescription());
                        System.out.println("                                    " + personnage.getNom());
                        System.out.println("********************************************************************************\n");
                        System.out.println("Tour " + tour + ":");
                        afficherOrdre();
                        System.out.println(partie.getDonjonCourant().getCarte().afficher());
                        afficherStatsSolo(personnage);
                        Action action = null;
                        System.out.println(personnage.getNom() + " il vous reste " + (3- i) + " actions que souhaitez-vous faire ?");
                        if(personnage instanceof Joueur){
                            action = recupererActionJoueur();
                        }
                        else{
                            action = recupererActionMonstre();
                        }
                        switch (action) {
                            case ATTAQUER:
                                if (personnage instanceof Joueur) {
                                    Joueur joueur = (Joueur) personnage;
                                    System.out.println("Voici les monstres disponibles : " + partie.getDonjonCourant().getMonstresString());
                                    System.out.println("Qui voulez-vous attaquer ? (Entrez le nom du monstre)");
                                    String cible = scanner.nextLine();
                                    Monstre monstreCible = null;
                                    for (Monstre m : partie.getDonjonCourant().getMonstres()) {
                                        if (m.getNom().equalsIgnoreCase(cible.trim())) {
                                            monstreCible = m;
                                            break;
                                        }
                                    }
                                    if (monstreCible != null) {
                                        joueur.attaquer(monstreCible);
                                    } else {
                                        System.out.println("Monstre introuvable.");
                                        i -= 1;
                                    }
                                    if (monstreCible.getPV() <= 0) {
                                        partie.getDonjonCourant().getMonstres().remove(monstreCible);
                                        partie.getDonjonCourant().getOrdreJeu().remove(monstreCible);
                                    }
                                    if (partie.getDonjonCourant().estTerminee()) {
                                        System.out.println("Tous les monstres ont été vaincus !");
                                        return;
                                    }
                                } else {
                                    Monstre monstre = (Monstre) personnage;
                                    System.out.print("Maitre du Jeu - " + monstre.getNom() + " attaque ");
                                    String nomCible = scanner.nextLine();
                                    Personnage ciblePersonnage = null;
                                    for (Personnage p : partie.getPersonnages()) {
                                        if (p.getNom().equalsIgnoreCase(nomCible)) {
                                            ciblePersonnage = p;
                                            break;
                                        }
                                    }
                                    if (ciblePersonnage != null) {
                                        monstre.attaquer(ciblePersonnage);
                                    } else {
                                        System.out.println("Cible introuvable.");
                                    }
                                }
                                break;
                            case DEPLACER:
                                System.out.println("Sur quelle case souhaitez vous vous déplacer ? (RAPPEL : Votre vitesse est de " + personnage.getVitesse() + ")");
                                String caseDestination = scanner.nextLine();
                                personnage.seDeplacer(convertirPosition(caseDestination));
                                break;
                            case EQUIPER:
                                Joueur joueur = (Joueur) personnage;
                                System.out.println("Voici votre inventaire : " + joueur.getInventaireString());
                                System.out.println("Voici votre équipement actuel : " + joueur.getEquipementPorte());
                                System.out.println("RAPPEL : Vous ne pouvez équiper qu'une arme et qu'une armure à la fois.");
                                System.out.println("Quel équipement voulez-vous équiper ? (Entrez le nom de l'équipement ou 'annuler' pour ne rien faire (cela ne vous coûtera pas de tour))");
                                String equipement = scanner.nextLine();
                                if (equipement.equalsIgnoreCase("annuler")) {
                                    System.out.println("Vous avez choisi de ne rien équiper.");
                                    i -= 1;
                                    break;
                                }
                                Equipement equipementAEquiper = null;
                                for (Equipement eq : joueur.getInventaire()) {
                                    if (eq.getNom().equalsIgnoreCase(equipement.trim())) {
                                        equipementAEquiper = eq;
                                        break;
                                    }
                                }
                                if (equipementAEquiper != null) {
                                    joueur.equiper(equipementAEquiper);
                                } else {
                                    System.out.println("Équipement introuvable dans votre inventaire.");
                                    i -= 1;
                                }
                                break;
                            case RAMASSER:
                                Joueur joueurr = (Joueur) personnage;
                                System.out.println("Voici les équipements disponibles dans le donjon : " + partie.getDonjonCourant().getEquipementString());
                                System.out.println("Entrer la case de l'équipement à ramasser : ");
                                String caseRamassage = scanner.nextLine();
                                if (partie.getDonjonCourant().getEquipement().containsKey(convertirPosition(caseRamassage))) {
                                    joueurr.seDeplacer(convertirPosition(caseRamassage));
                                }
                                break;
                            case COMMENTER:
                                System.out.print(personnage.getNom() + " - ");
                                scanner.nextLine();
                                break;
                            case LAISSER_COMMENTER:
                                System.out.print("Maître du Jeu - ");
                                scanner.nextLine();
                                break;
                            case LANCER_SORT:
                                Joueur joueurSort = (Joueur) personnage;
                                if (!joueurSort.getSorts().isEmpty()) {
                                    System.out.println("Voici vos sorts disponibles : " + joueurSort.getSortsString());
                                    System.out.println("Quel sort voulez-vous lancer ? (Entrez le nom du sort ou 'annuler' pour ne rien faire)");
                                    String nomSort = scanner.nextLine();
                                    if (nomSort.equalsIgnoreCase("annuler")) {
                                        System.out.println("Vous avez choisi de ne rien faire.");
                                        i -= 1;
                                        break;
                                    }
                                    Sort sortChoisi = null;
                                    for (Sort s : joueurSort.getSorts()) {
                                        if (s.getNom().equalsIgnoreCase(nomSort.trim())) {
                                            sortChoisi = s;
                                            break;
                                        }
                                    }
                                    if (sortChoisi == null) {
                                        System.out.println("Sort introuvable.");
                                        i -= 1;
                                        break;
                                    }
                                    int nbCibles = sortChoisi.getNombreCiblesRequises();
                                    List<Personnage> cibles = new ArrayList<>();
                                    for (int c = 0; c < nbCibles; c++) {
                                        System.out.println("Entrez le nom de la cible " + (c + 1) + " :");
                                        String nomCible = scanner.nextLine();
                                        Personnage cibleTrouvee = null;
                                        for (Personnage p : partie.getPersonnages()) {
                                            if (p.getNom().equalsIgnoreCase(nomCible.trim())) {
                                                cibleTrouvee = p;
                                                break;
                                            }
                                        }
                                        if (cibleTrouvee == null) {
                                            System.out.println("Cible introuvable.");
                                            c -= 1;
                                            continue;
                                        }
                                        cibles.add(cibleTrouvee);
                                    }
                                    String resultat = sortChoisi.lancer(joueurSort, cibles);
                                    System.out.println(resultat);
                                }
                                else {
                                    System.out.println("Vous ne connaissez aucun sorts.");
                                    i -= 1;
                                }
                        }
                    }
                }
            }
        }
        System.out.println("Victoire ! Bien joué à tous les joueurs !");
    }



    public void creerJoueur() {
        System.out.print("Entrez le nombre de joueurs (3 à 5) : ");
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
        }

    }

    public void afficherStatsSolo(Personnage personnage){
        System.out.println(personnage.getNom());
        System.out.println("    Vie : " + personnage.getPV() + " / " + personnage.getPVMax());
        if(personnage instanceof Joueur) {
            Joueur joueur = (Joueur) personnage;
            String aucune = "Aucune";
            if(joueur.getArmure() == null) {
                System.out.println("    Armure : " + aucune);;
            }
            else {
                System.out.println("    Armure : " + joueur.getArmureString());
            }
            if(joueur.getArme() == null) {
                System.out.println("    Arme : " + aucune);;
            }
            else {
                System.out.println("    Arme : " + joueur.getArmeString());
            }
            System.out.println("    Inventaire : " + joueur.getInventaireString());
        }
        System.out.println("    Force : " + personnage.getForce());
        System.out.println("    Dextérité : " + personnage.getDexterite());
        System.out.println("    Vitesse : " + personnage.getVitesse() + "\n");

    }

    public MaitreDuJeu creerMaitreDuJeu(){
        System.out.print("Entrez le nom du Maitre du Jeu : ");
        String nom = scanner.nextLine();
        return new MaitreDuJeu(nom);
    }

    public Action recupererActionJoueur() {
        while (true) {
            try {
                System.out.println("1. Attaquer");
                System.out.println("2. Se déplacer");
                System.out.println("3. S'équiper");
                System.out.println("4. Ramasser un équipement");
                System.out.println("5. Commenter");
                System.out.println("6. Laisser le Maître du Jeu commenter");
                System.out.println("7. Lancer un sort");
                String input = scanner.nextLine().trim();
                int choix = Integer.parseInt(input);
                return switch (choix) {
                    case 1 -> Action.ATTAQUER;
                    case 2 -> Action.DEPLACER;
                    case 3 -> Action.EQUIPER;
                    case 4 -> Action.RAMASSER;
                    case 5 -> Action.COMMENTER;
                    case 6 -> Action.LAISSER_COMMENTER;
                    case 7 -> Action.LANCER_SORT;
                    default -> throw new IllegalArgumentException("Choix invalide.");
                };
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Veuillez entrer un nombre entre 1 et 7.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Action recupererActionMonstre() {
        while (true) {
            try {
                System.out.println("1. Attaquer");
                System.out.println("2. Se déplacer");
                String input = scanner.nextLine().trim();
                int choix = Integer.parseInt(input);
                return switch (choix) {
                    case 1 -> Action.ATTAQUER;
                    case 2 -> Action.DEPLACER;
                    case 3 -> Action.LAISSER_COMMENTER;
                    default -> throw new IllegalArgumentException("Choix invalide.");
                };
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Veuillez entrer un nombre entre 1 et 2.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void afficherOrdre() {
        int indexActuel = partie.getDonjonCourant().getOrdreJeu().indexOf(partie.getDonjonCourant().getOrdreJeu().get(0));
        for (int i = 0; i < partie.getDonjonCourant().getOrdreJeu().size(); i++) {
            Personnage p = partie.getDonjonCourant().getOrdreJeu().get(i);
            String fleche = (i == indexActuel) ? "-> " : "   ";
            if (p instanceof Joueur joueur) {
                String prefix = joueur.getNom().length() >= 3 ? joueur.getNom().substring(0, 3) : joueur.getNom();
                System.out.println(fleche + prefix + " " + joueur.getNom() + " (" + joueur.getRace().getNom() + " " + joueur.getClasse().getNom() + ", " +
                        joueur.getPV() + "/" + joueur.getPVMax() + ")");
            } else if (p instanceof Monstre monstre) {
                String prefix = "X";
                if (monstre.getPortee() > 1) {
                    prefix += "^";
                } else {
                    prefix += "(";
                }
                prefix += monstre.getNumero();
                System.out.println(fleche + prefix + " " + monstre.getNom() + " (" + monstre.getPV() + "/" + monstre.getPVMax() + " PV)");
            } else {
                System.out.println(fleche + p.getNom() + " (" + p.getPV() + "/" + p.getPVMax() + " PV)");
            }
        }
    }

    public void initialiserMonstre() {
        try {
            System.out.println("Entrez le nom du monstre :");
            String nomMonstre = scanner.nextLine();
            int numeroMonstre = partie.getDonjonCourant().getMonstres().size() + 1;
            System.out.println("Le monstre est un mélée ? (O/N)");
            String reponseMelee = scanner.nextLine();
            boolean estMelee = reponseMelee.equalsIgnoreCase("O");
            int force;
            int dexterite;
            int portee = 0;
            if(estMelee){
                System.out.println("Entrez la force du monstre :");
                force = Integer.parseInt(scanner.nextLine());
                dexterite = 0;
                portee = 1;
            }
            else {
                System.out.println("Entrez la dextérité du monstre :");
                dexterite = Integer.parseInt(scanner.nextLine());
                force = 0;
                System.out.println("Entrez la portée du monstre :");
                portee = Integer.parseInt(scanner.nextLine());
            }
            System.out.println("Entrez les PV du monstre :");
            int PV = Integer.parseInt(scanner.nextLine());
            System.out.println("Entrez la vitesse du monstre :");
            int vitesse = Integer.parseInt(scanner.nextLine());
            System.out.println("Entrez l'initiative du monstre :");
            int initiative = Integer.parseInt(scanner.nextLine());
            System.out.println("Entrez la classe d'armure du monstre :");
            int classeArmure = Integer.parseInt(scanner.nextLine());
            partie.creerMonstre(nomMonstre, numeroMonstre, PV, force, dexterite, vitesse, initiative, portee, classeArmure);
        } catch (NumberFormatException e) {
            System.out.println("Entrée invalide : veuillez entrer un nombre entier pour les valeurs numériques.");
            initialiserMonstre();
        } catch (Exception e) {
            System.out.println("Une erreur est survenue lors de la création du monstre : " + e.getMessage());
            initialiserMonstre();
        }
    }

    public void equiper(String reponse, Joueur joueur) {
        while (reponse.equalsIgnoreCase("O")) {
            afficherStatsSolo(joueur);
            System.out.println("Quel équipement voulez-vous équiper ? (Entrez le nom de l'équipement ou 'annuler' pour ne rien équiper.)");
            String equipement = scanner.nextLine();
            if (equipement.equalsIgnoreCase("annuler")) {
                System.out.println("Vous avez choisi de ne rien équiper.");
                break;
            }
            Equipement equipementAEquiper = null;
            for (Equipement eq : joueur.getInventaire()) {
                if (eq.getNom().equalsIgnoreCase(equipement.trim())) {
                    equipementAEquiper = eq;
                    break;
                }
            }
            if (equipementAEquiper != null) {
                joueur.equiper(equipementAEquiper);
                System.out.println("Vous avez équipé : " + equipementAEquiper.getNom());
            } else {
                System.out.println("Équipement introuvable dans votre inventaire.");
            }
            System.out.println("Souhaitez-vous équiper un autre équipement ? (O/N)");
            reponse = scanner.nextLine();
        }
    }

    public static Position convertirPosition(String saisie) {
        if (saisie == null || saisie.length() < 2) {
            throw new IllegalArgumentException("Format de position invalide.");
        }
        char lettre = Character.toUpperCase(saisie.charAt(0));
        int x = lettre - 'A';
        int y = Integer.parseInt(saisie.substring(1)) - 1;
        return new Position(x, y);
    }
}