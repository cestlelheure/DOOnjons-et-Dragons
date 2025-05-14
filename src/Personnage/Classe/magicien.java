package Personnage.Classe;

import Personnage.Joueur;

public class magicien implements Classe{

    @Override
    public int getPointsDeVieBase(){
        return 12;
    }

    @Override
    public String getNom(){
        return "magicien";
    }

}
