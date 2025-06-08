package jeu;

import equipement.Equipement;
import personnage.Joueur;
import personnage.Monstre;
import personnage.Personnage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Donjon {
    private Carte carte;
    private List<Position> positions;
    private List<Personnage> ordreJeu;
    private List<Monstre> monstres = new ArrayList<>();
    private HashMap<Position, Equipement> equipement;
    private int personnageCourant;
    private boolean estTermine;
    private boolean victoire;
    private String description;

    public Donjon(String description) {
        this.description = description;
        this.carte = new Carte(0, 0);
        this.positions = new ArrayList<>();
        this.ordreJeu = new ArrayList<>();
        this.equipement = new HashMap<>();
        this.personnageCourant = 0;
        this.estTermine = false;
        this.victoire = false;
    }

    public void preparerDonjon() {
        // Initialisation des positions et des personnages
        for (Personnage personnage : ordreJeu) {
            Position position = new Position((int) (Math.random() * carte.getLargeur()), (int) (Math.random() * carte.getHauteur()));
            while (!carte.estAccessible(position)) {
                position = new Position((int) (Math.random() * carte.getLargeur()), (int) (Math.random() * carte.getHauteur()));
            }
            personnage.setPosition(position);
            positions.add(position);
            carte.placerPersonnage(position, personnage);
        }
    }

    public void demarrerCombat() {
        determinerOrdreInitiative();
        personnageCourant = 0;
    }

    public void determinerOrdreInitiative() {
        ordreJeu.sort(Comparator.comparingInt(Personnage::getInitiative).reversed());
    }

    public Personnage tourSuivant() {
        if (ordreJeu.isEmpty()) {
            return null;
        }
        personnageCourant = (personnageCourant + 1) % ordreJeu.size();
        return ordreJeu.get(personnageCourant);
    }

    public String executerAction(Action action) {
        Personnage personnage = getPersonnageCourant();
        if (personnage == null) {
            return "Aucun personnage à jouer.";
        }

        switch (action) {
            case ATTAQUER:
                return personnage.getNom() + " attaque !";
            case DEPLACER:
                return personnage.getNom() + " se déplace.";
            case EQUIPER:
                return personnage.getNom() + " équipe un objet.";
            case RAMASSER:
                return personnage.getNom() + " ramasse un objet.";
            case COMMENTER:
                return personnage.getNom() + " commente l'action.";
            default:
                return "Action inconnue.";
        }
    }

    public boolean estTerminee()
    {
        return monstres.isEmpty();
    }

    public boolean estVictoire() {
        return victoire;
    }

    public String getDescription() {
        return description;
    }

    public void ajouterPersonnage(Personnage personnage, Position position) {
        if (carte.estAccessible(position)) {
            carte.placerPersonnage(position, personnage);
            ordreJeu.add(personnage);
            positions.add(position);
        }
    }

    public void ajouterEquipement(Equipement equipement, Position position) {
        if (carte.estAccessible(position)) {
            carte.ajouterEquipement(position, equipement);
            this.equipement.put(position, equipement);
        }
    }

    public void ajouterObstacle(Position position) {
        if (carte.estAccessible(position)) {
            carte.ajouterObstacle(position);
        }
    }

    public Personnage getPersonnageCourant() {
        if (ordreJeu.isEmpty()) {
            return null;
        }
        return ordreJeu.get(personnageCourant);
    }

    public Carte getCarte() {
        return carte;
    }

    public List<Position> getPositions() {
        return positions;
    }

    public List<String> getOrdreJeuString() {
        determinerOrdreInitiative();
        List<String> noms = new ArrayList<>();
        for (Personnage p : ordreJeu) {
            noms.add(p.getNom());
        }
        return noms;
    }

    public List<Personnage> getOrdreJeu() {
        determinerOrdreInitiative();
        return ordreJeu;
    }

    public List<Monstre> getMonstres() {
        return monstres;
    }

    public String getEquipementString() {
        String equipements = "";
        for (var entry : equipement.entrySet()) {
            equipements += entry.getKey().toString() + " : " + entry.getValue().toString() + " ; ";
        }
        return equipements;
    }

   public HashMap<Position, Equipement> getEquipement() {
        return equipement;
    }


}