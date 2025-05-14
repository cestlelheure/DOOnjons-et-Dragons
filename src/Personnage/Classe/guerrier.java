package Personnage.Classe;

import Personnage.Joueur;

public class guerrier implements Classe{

    @Override
    public int getPointsDeVieBase(){
        return 20;
    }

    @Override
    public String getNom(){
        return "guerrier";
    }

}
