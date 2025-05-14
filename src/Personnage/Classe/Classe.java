package Personnage.Classe;

import equipement.Equipement;
import Personnage.Joueur;

import java.util.List;

public interface Classe {
    List<Equipement> initialiserEquipement(Joueur joueur);
    int getPointsDeVieBase();
    String getNom();
}
