package Personnage.Classe;

import Personnage.Joueur;

public class clerc implements Classe{

    @Override
    public int getPointsDeVieBase(){
        return 16;
    }

    @Override
    public String getNom(){
        return "clerc";
    }
}
