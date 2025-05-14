package Personnage.Classe;

import equipement.*;
import Personnage.Joueur;

import java.util.List;

public class magicien implements Classe{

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
