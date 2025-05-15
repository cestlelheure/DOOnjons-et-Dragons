package personnage.classe;

import equipement.*;
import personnage.Joueur;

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

}
