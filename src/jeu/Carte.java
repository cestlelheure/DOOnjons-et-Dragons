package jeu;

import equipement.Equipement;
import personnage.Joueur;
import personnage.Monstre;
import personnage.Personnage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Carte
{
    private int largueur;
    private int hauteur;
    private Set<Position> obstacle;
    private Map<Position, Equipement> equipement;
    private Map<Position, Personnage> personnages;

    public Carte(int largueur, int hauteur) {
        this.largueur = largueur;
        this.hauteur = hauteur;
        this.obstacle = new HashSet<>();
        this.equipement = new HashMap<>();
        this.personnages = new HashMap<>();
    }

    public void ajouterObstacle(Position position)
    {
        if (estAccessible(position))
        {
            obstacle.add(position);
        }
    }

    public void ajouterEquipement(Position position, Equipement equipement)
    {
        if (estAccessible(position))
        {
            this.equipement.put(position, equipement);
        }
    }

    public void placerPersonnage(Position position, Personnage personnage)
    {
        if (estAccessible(position))
        {
            personnages.put(position, personnage);
        }
    }

    public boolean estAccessible(Position position)
    {
        return !obstacle.contains(position) && !personnages.containsKey(position) && !equipement.containsKey(position);
    }

    public Map<Position, Equipement> getEquipement()
    {
        return equipement;
    }

    public Set<Position> getObstacle()
    {
        return obstacle;
    }

    public Map<Position, Personnage> getPersonnage()
    {
        return personnages;
    }

    public int getLargeur()
    {
        return largueur;
    }

    public int getHauteur()
    {
        return hauteur;
    }

    public String afficher()
    {
        int largeur = this.getLargeur();
        int hauteur = this.getHauteur();

        StringBuilder sb = new StringBuilder();
        sb.append("      ");

        for (int i = 0; i < largeur; i++)
        {
            char c = (char) ('A' + i);
            sb.append(c).append("  ");
        }

        sb.append("\n");
        sb.append("   *");

        for (int i = 0; i < largeur * 3 + 1; i++)
        {
            sb.append("-");
        }
        sb.append("*\n");

        for (int y = 0; y < hauteur; y++)
        {
            int displayY = y + 1;

            if (displayY < 10)
            {
                sb.append(displayY).append("  |  ");
            }
            else if (displayY < 100)
            {
                sb.append(displayY).append(" |  ");
            }
            else
            {
                sb.append(displayY).append("|  ");
            }

            for (int x = 0; x < largeur; x++)
            {
                Position pos = new Position(x, y);

                if (obstacle.contains(pos))
                {
                    sb.append("[ ]");
                }

                else if (equipement.containsKey(pos))
                {
                    sb.append("*  ");
                }
                else if (personnages.containsKey(pos))
                {
                    Personnage p = personnages.get(pos);
                    if (p instanceof Joueur) {
                        String nom = p.getNom().substring(0, Math.min(3, p.getNom().length()));
                        while (nom.length() < 3) {
                            nom += " ";
                        }
                        sb.append(nom);
                    } else if (p instanceof Monstre) {
                        Monstre m = (Monstre) p;
                        char espece = m.getM_espece().charAt(0);
                        char orientation = m.estMelee() ? '(' : '^';
                        sb.append(espece).append(orientation).append(" ");
                    }
                }
                else {
                    sb.append(".  ");
                }
            }
            sb.append("|\n");
        }

        sb.append("   *");
        for (int i = 0; i < largeur * 3 + 1; i++) {
            sb.append("-");
        }
        sb.append("*\n");

        sb.append("    * Equipement   |   [ ] Obstacle  |\n");

        return sb.toString();
    }

    public void setLargeur(int largueur) {
        this.largueur = largueur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }
}
