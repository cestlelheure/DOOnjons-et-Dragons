package jeu;

import equipement.Equipement;
import personnage.Personnage;

import java.util.Map;
import java.util.Set;

public class Carte
{
    private int largueur;
    private int hauteur;
    private Set<Position> obstacle;
    private Map<Position, Equipement> equipement;
    private Map<Position, Position> personnages;

    public Carte(int largueur, int hauteur)
    {
        this.largueur = largueur;
        this.hauteur = hauteur;
    }

    public void ajouterObstacle(Position position)
    {
        obstacle.add(position);
    }

    public void ajouterEquipement(Position position, Equipement equipement)
    {
        this.equipement.put(position, equipement);
    }

    public void placerPersonnage(Position position, Personnage personnage)
    {
        if (estAccessible(position))
        {
            personnages.put(position, personnage.getPosition());
        }
    }

    public void deplacerPersonnage(Position Debut, Position Fin)
    {
        if (estAccessible(Debut) && estAccessible(Fin))
        {
            //A COMPLETER
        }
    }

    public boolean estAccessible(Position position)
    {
        return !obstacle.contains(position) && !personnages.containsKey(position);
    }

    public Equipement getEquipement(Position position)
    {
        return equipement.get(position);
    }

    public Equipement retirerEquipement(Position position)
    {
        return equipement.remove(position);
    }

    public Personnage getPersonnage(Position position)
    {
        return personnages.get(position);
    }

    public int getLargueur()
    {
        return largueur;
    }

    public int getHauteur()
    {
        return hauteur;
    }

    public String afficher()
    {
        // A COMPLETER
        return "";
    }
}
