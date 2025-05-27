package personnage.classe;

import equipement.Equipement;
import personnage.Joueur;

import java.util.List;

public interface Classe {
    List<Equipement> initialiserEquipement(Joueur joueur);
    int getPointsDeVieBase();
    String getNom();

    static Classe fromString(String nom){
        return switch (nom.toLowerCase()) {
            case "guerrier" -> new Guerrier();
            case "clerc" -> new Clerc();
            case "roublard" -> new Roublard();
            case "magicien" -> new Magicien();
            default -> throw new IllegalArgumentException("Classe inconnue : " + nom);
        };
    }
    void initialiserSorts(Joueur joueur) ;

}
