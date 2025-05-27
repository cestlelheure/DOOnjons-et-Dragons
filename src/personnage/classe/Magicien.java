package personnage.classe;

import equipement.*;
import personnage.Joueur;
import sort.ArmeMagique;
import sort.BoogieWoogie;
import sort.Guerison;

import java.util.List;

public class Magicien implements Classe{

    @Override
    public List<Equipement> initialiserEquipement(Joueur joueur){
        Equipement Baton = new Baton();
        Equipement Fronde = new Fronde();

        joueur.ramasserEquipement(Baton);
        joueur.ramasserEquipement(Fronde);
        return List.of(Baton, Fronde);
    }

    @Override
    public int getPointsDeVieBase(){
        return 12;
    }

    @Override
    public String getNom(){
        return "magicien";
    }

    @Override
    public void initialiserSorts(Joueur joueur) {
        joueur.getSorts().add(new BoogieWoogie());
        joueur.getSorts().add(new Guerison());
        joueur.getSorts().add(new ArmeMagique());
    }
}
