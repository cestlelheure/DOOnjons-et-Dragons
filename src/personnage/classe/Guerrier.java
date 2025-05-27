package personnage.classe;

import equipement.*;
import personnage.Joueur;
import sort.Guerison;

import java.util.List;

public class Guerrier implements Classe{

    @Override
    public List<Equipement> initialiserEquipement(Joueur joueur){
        Equipement CotteDeMaille = new CotteDeMailles();
        Equipement EpeeLongue = new EpeeLongue();
        Equipement ArbaleteLegere = new ArbaleteLegere();

        joueur.ramasserEquipement(CotteDeMaille);
        joueur.ramasserEquipement(EpeeLongue);
        joueur.ramasserEquipement(ArbaleteLegere);
        return List.of(CotteDeMaille, EpeeLongue, ArbaleteLegere);
    }

    @Override
    public int getPointsDeVieBase(){
        return 20;
    }

    @Override
    public String getNom(){
        return "guerrier";
    }

    @Override
    public void initialiserSorts(Joueur joueur) {
    }
}
