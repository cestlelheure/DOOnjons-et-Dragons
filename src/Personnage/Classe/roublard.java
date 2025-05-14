package Personnage.Classe;

import Personnage.Joueur;

public class roublard implements Classe{

    @Override
    public int getPointsDeVieBase(){
        return 16;
    }

    @Override
    public String getNom(){
        return "roublard";
    }
}
