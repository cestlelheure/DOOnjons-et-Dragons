package personnage.classe;

import equipement.Equipement;
import personnage.Joueur;

import java.util.List;

public interface Classe {
    List<Equipement> initialiserEquipement(Joueur joueur);
    int getPointsDeVieBase();
    String getNom();
}
