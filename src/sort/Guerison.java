package sort;

import personnage.Joueur;
import personnage.Personnage;
import jeu.Des;
import personnage.classe.Classe;
import personnage.classe.Magicien;

import java.util.List;

public class Guerison implements Sort{

    @Override
    public String getNom() {
        return "Guerison";
    }

    @Override
    public String getDescription() {
        return "le personnage détenteur du sort peut choisir un personnage (y compris lui-même) et lance 1d10 pour connaître le nombre de " +
                "points de vie que le personnage visé regagnera. Le personnage soigné ne peut pas dépasser le nombre de points de vie qu'il avait à sa création.";
    }

    @Override
    public String lancer(Joueur lanceur, List<Personnage> cible) {
        /*if (cible.size() != getNombreCiblesRequises()) {
            return "Le sort de guérison nécessite une seule cible.";
        }
        Personnage personnageCible = cible.get(0);
        if (!estCibleValide(personnageCible)) {
            return "La cible n'est pas valide pour le sort de guérison.";
        }
        int pointsDeVieRecuperes = Des.lancer1D10();
        personnageCible.recupererPointsDeVie(pointsDeVieRecuperes);
        return personnageCible.getNom() + " a récupéré " + pointsDeVieRecuperes + " points de vie.";

         */
        return "";
    }

    @Override
    public boolean estCibleValide(Personnage cible) {
        return cible.getPV() < cible.getPVMax();
    }

    @Override
    public int getNombreCiblesRequises() {
        return 1;
    }

}
