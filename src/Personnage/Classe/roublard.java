package Personnage.Classe;

import equipement.*;
import Personnage.Joueur;

import java.util.List;

public class roublard implements Classe{

    @Override
    public List<Equipement> initialiserEquipement(Joueur joueur){
        Equipement Rapiere = new Rapiere();
        Equipement ArcCourt = new ArcCourt();

        joueur.ramasserEquipement(Rapiere);
        joueur.ramasserEquipement(ArcCourt);
        return List.of(Rapiere, ArcCourt);
    }

    @Override
    public int getPointsDeVieBase(){
        return 16;
    }

    @Override
    public String getNom(){
        return "roublard";
    }
}
