package maitredujeu;

import equipement.Arme;
import equipement.Equipement;
import jeu.Des;
import jeu.Donjon;
import jeu.Position;
import personnage.Monstre;
import personnage.Personnage;
import jeu.Partie;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MaitreDuJeu {
    private final String m_nom;
    private Partie m_partie;
    private Scanner scanner;

    public MaitreDuJeu(String nom)
    {
        this.m_nom = nom;
        this.scanner = new Scanner(System.in);
    }

    public Donjon creerDonjon(String description)
    {
        m_partie.getDonjons().add(new Donjon(description));
        return new Donjon(description);
    }

    public Monstre creerMonstre(String espece, int numero, int PV, int force, int dexterite, int vitesse, int initiative, int portee, int degats, int classeArmure)
    {
        Monstre monstre = new Monstre(espece, numero, PV, force, dexterite, vitesse, initiative, portee, degats, classeArmure);
        m_partie.getPersonnages().add(monstre);
        return monstre;
    }

    public void positionnerPersonnages(List<Personnage> personnage) {
        for (int i = 0; i < personnage.size(); i++) {
            boolean positionValide = false;
            Position position = null;
            System.out.println(m_partie.getDonjonCourant().getCarte().afficher());
            while (!positionValide) {
                try {
                    System.out.println("Entrez la position de " + personnage.get(i).getNom() + " (ex: B3) :");
                    String saisie = scanner.nextLine().trim();
                    position = ihm.InterfaceConsole.convertirPosition(saisie);
                    if (m_partie.getDonjonCourant().getPositions().contains(position)) {
                        System.out.println("Cet emplacement est déjà occupé.");
                    } else {
                        positionValide = true;
                    }
                } catch (Exception e) {
                    System.out.println("Format invalide ou erreur: " + e.getMessage());
                }
            }
            personnage.get(i).setPosition(position);
            m_partie.getDonjonCourant().ajouterPersonnage(personnage.get(i), position);
            m_partie.getDonjonCourant().getCarte().placerPersonnage(position, personnage.get(i));
            m_partie.getDonjonCourant().getPositions().add(position);
        }
    }

    public void positionnerEquipements()
    {
        System.out.println("Entrez le nombre d'équipements à positionner :");
        int nbEquipements = Integer.parseInt(scanner.nextLine());
        for(int i = 0; i < nbEquipements; i++)
        {
            System.out.println("Quel équipement voulez-vous positionner ?\n" +
                "1. Arbalète légère\n" +
                "2. Arc court\n" +
                "3. Armure d'écailles\n" +
                "4. Bâton\n" +
                "5. Cotte de mailles\n" +
                "6. Demi-plate\n" +
                "7. Épee a deux mains\n" +
                "8. Épee longue\n" +
                "9. Fronde\n" +
                "10. Harnois\n" +
                "11. Masse d'armes\n" +
                "12. Rapière");
            String choixEquipement = scanner.nextLine();
            Equipement equipement;
            switch (choixEquipement) {
                case "1":
                    equipement = new equipement.ArbaleteLegere();
                    break;
                case "2":
                    equipement = new equipement.ArcCourt();
                    break;
                case "3":
                    equipement = new equipement.ArmureEcailles();
                    break;
                case "4":
                    equipement = new equipement.Baton();
                    break;
                case "5":
                    equipement = new equipement.CotteDeMailles();
                    break;
                case "6":
                    equipement = new equipement.DemiPlate();
                    break;
                case "7":
                    equipement = new equipement.EpeeADeuxMains();
                    break;
                case "8":
                    equipement = new equipement.EpeeLongue();
                    break;
                case "9":
                    equipement = new equipement.Fronde();
                    break;
                case "10":
                    equipement = new equipement.Harnois();
                    break;
                case "11":
                    equipement = new equipement.MasseDArmes();
                    break;
                case "12":
                    equipement = new equipement.Rapiere();
                    break;
                default:
                    System.out.println("Équipement inconnu.");
                    continue;
            }
            System.out.println("Entrez la coordonnée x de " + equipement + " :");
            int x = Integer.parseInt(scanner.nextLine());
            System.out.println("Entrez la coordonnée y de " + equipement + " :");
            int y = Integer.parseInt(scanner.nextLine());
            if(m_partie.getDonjonCourant().getPositions().contains(new Position(x, y)))
            {
                System.out.println("Cet emplacement est déjà occupé.");
            }
            else
            {
                m_partie.getDonjonCourant().getPositions().add(new Position(x, y));
                m_partie.getDonjonCourant().getCarte().ajouterEquipement(new Position(x, y), equipement);
            }
        }
    }

    public void ajouterObstacle()
    {
        System.out.println("Combien d'obstacles souhaitez-vous ajouter ?");
        for(int i = 0; i < Integer.parseInt(scanner.nextLine()); i++)
        {
            System.out.println("Entrez la coordonnée x de l'obstacle " + (i + 1) + " :");
            int x = Integer.parseInt(scanner.nextLine());
            System.out.println("Entrez la coordonnée y de l'obstacle " + (i + 1) + " :");
            int y = Integer.parseInt(scanner.nextLine());
            if(m_partie.getDonjonCourant().getPositions().contains(new Position(x, y)))
            {
                System.out.println("Cet emplacement est déjà occupé.");
            }
            else
            {
                m_partie.getDonjonCourant().getPositions().add(new Position(x, y));
                m_partie.getDonjonCourant().getCarte().ajouterObstacle(new Position(x, y));
            }
        }
    }

    public void infligerDegats(Personnage personnage)
    {
        System.out.println("Combien de dés souhaitez-vous lancer pour infliger des dégâts ?");
        int nbDes = Integer.parseInt(scanner.nextLine());
        System.out.println("Quel est le type de faces sur ces dés ?");
        int nbFaces = Integer.parseInt(scanner.nextLine());
        Des.lancer(nbDes, nbFaces);
    }


    public String presenterContexte(Donjon donjon)
    {
        if (donjon == null || donjon.getCarte() == null) {
            return "Le donjon ou la carte est introuvable.";
        }

        StringBuilder contexte = new StringBuilder();
        contexte.append("Description du donjon : ").append(donjon.getDescription()).append("\n");

        contexte.append("Dimensions de la carte : ").append(donjon.getCarte().getLargeur())
                .append(" x ").append(donjon.getCarte().getHauteur()).append("\n");

        contexte.append("Obstacles présents : ").append(donjon.getCarte().getObstacle().size()).append("\n");
        contexte.append("Équipements disponibles : ").append(donjon.getCarte().getEquipement().size()).append("\n");


        contexte.append("Personnages dans le donjon :\n");
        Map<Position, Personnage> personnages = donjon.getCarte().getPersonnage();
        if (personnages != null && !personnages.isEmpty())
        {
            for (Personnage personnage : personnages.values())
            {
                contexte.append("- ").append(personnage.getNom())
                        .append(" (Position : ").append(personnage.getPosition().getX())
                        .append(", ").append(personnage.getPosition().getY()).append(")\n");
            }
        } else {
            contexte.append("Aucun personnage présent.\n");
        }

        return contexte.toString();
    }

    public void MenuMJ(){
        boolean continuer = true;
        while(continuer) {
            System.out.println("Menu du maitre du jeu :");
            System.out.println("1. Créer un donjon");
            System.out.println("2. Créer un monstre");
            System.out.println("3. Positionner les personnages");
            System.out.println("4. Positionner les équipements");
            System.out.println("5. Ajouter des obstacles");
            System.out.println("6. Infliger des dégâts");
            System.out.println("7. Quitter le menu");
            System.out.print("Choisissez une option : ");
            String choix = scanner.nextLine();
            switch (choix) {
                case "1":
                    /*if(m_partie.getDonjonCourant() != null) {
                        System.out.println("Un donjon existe déjà. Voulez-vous le supprimer ? (O/N)");
                        String reponse = scanner.nextLine();
                        if (reponse.equalsIgnoreCase("O")) {
                            creerDonjon();
                        }
                    } else {
                        */
                    System.out.println("Entrez la description du donjon :");
                    String description = scanner.nextLine();
                    creerDonjon(description);

                    break;
                case "2":
                    System.out.println("Entrez le nom du monstre :");
                    String nomMonstre = scanner.nextLine();
                    System.out.println("Entrez le numéro du monstre :");
                    int numeroMonstre = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez les PV du monstre :");
                    int PV = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez la force du monstre :");
                    int force = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez la dextérité du monstre :");
                    int dexterite = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez la vitesse du monstre :");
                    int vitesse = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez l'initiative du monstre :");
                    int initiative = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez la portée du monstre :");
                    int portee = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez les dégâts du monstre :");
                    int degats = Integer.parseInt(scanner.nextLine());
                    System.out.println("Entrez la classe d'armure du monstre :");
                    int classeArmure = Integer.parseInt(scanner.nextLine());

                    creerMonstre(nomMonstre, numeroMonstre, PV, force, dexterite, vitesse, initiative, portee, degats, classeArmure);

                    break;
                case "3":
                    positionnerPersonnages(m_partie.getPersonnages());
                    break;
                case "4":
                    positionnerEquipements();
                    break;
                case "5":
                    ajouterObstacle();
                    break;
                case "6":
                    System.out.println("Personnages disponibles :");
                    int i = 0;
                    for (Personnage p : m_partie.getPersonnages()) {
                        System.out.println(i + "- " + p.getNom());
                        i++;
                    }
                    System.out.println("Entrez le nom du personnage à qui vous souhaitez infliger des dégâts :");
                    String nomPersonnage = scanner.nextLine();
                    for (int j = 0; j < m_partie.getPersonnages().size(); j++) {
                        if (m_partie.getPersonnages().get(j).getNom().equals(nomPersonnage)) {
                            infligerDegats(m_partie.getPersonnages().get(j));
                            break;
                        }
                    }
                    break;
                case "7":
                    continuer = false;
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }

    public String getNom()
    {
        return m_nom;
    }

    public void setPartie(Partie partie) {
        this.m_partie = partie;
    }

    public void creerDimensionsDonjon() {
        System.out.println("Entrez la largeur du donjon :");
        int largeur = Integer.parseInt(scanner.nextLine());
        System.out.println("Entrez la hauteur du donjon :");
        int hauteur = Integer.parseInt(scanner.nextLine());
        m_partie.getDonjonCourant().getCarte().setLargeur(largeur);
        m_partie.getDonjonCourant().getCarte().setHauteur(hauteur);
    }
}