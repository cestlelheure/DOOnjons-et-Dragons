package sort;

import jeu.Position;
import personnage.Joueur;
import personnage.Personnage;
import personnage.classe.Classe;

import java.util.List;

public class BoogieWoogie implements Sort{

    @Override
    public String getNom() {
        return "Boogie Woogie";
    }
    @Override
    public String getDescription() {
        return "Le personnage détenteur du sort peut choisir deux personnages (y compris lui-même)," +
                " de deux monstres ou d'un personnage (y compris lui-même) et d'un monstre et échanger leur " +
                "position dans le donjon.";
    }

    @Override
    public String lancer(Joueur lanceur, List<Personnage> cible) {
        if (cible.size() != getNombreCiblesRequises()) {
            return "Le sort Boogie Woogie nécessite deux cibles.";
        }
        Personnage personnageCible1 = cible.get(0);
        Personnage personnageCible2 = cible.get(1);
        if (!estCibleValide(personnageCible1) || !estCibleValide(personnageCible2)) {
            return "Les cibles ne sont pas valides pour le sort Boogie Woogie.";
        }
        Position tempPosition = personnageCible1.getPosition();
        personnageCible1.setPosition(personnageCible2.getPosition());
        personnageCible2.setPosition(tempPosition);
        return "Les positions de " + personnageCible1.getNom() + " et " + personnageCible2.getNom() + " ont été échangées.";
    }

    @Override
    public boolean estCibleValide(Personnage cible) {
        return cible != null && cible.getPosition() != null;
    }

    @Override
    public int getNombreCiblesRequises() {
        return 2;
    }

}
