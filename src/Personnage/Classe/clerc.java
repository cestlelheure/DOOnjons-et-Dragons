package Personnage.Classe;

import equipement.Equipement;
import equipement.*;
import Personnage.Joueur;

import java.util.List;

public class clerc implements Classe{

    @Override
    public List<Equipement> initialiserEquipement(Joueur joueur){
        Equipement MasseDArmes = new MasseDArmes();
        Equipement ArmureEcailles = new ArmureEcailles();
        Equipement ArbaleteLegere = new ArbaleteLegere();

        joueur.ramasserEquipement(MasseDArmes);
        joueur.ramasserEquipement(ArmureEcailles);
        joueur.ramasserEquipement(ArbaleteLegere);
        return List.of(MasseDArmes, ArmureEcailles, ArbaleteLegere);
    }

    @Override
    public int getPointsDeVieBase(){
        return 16;
    }

    @Override
    public String getNom(){
        return "clerc";
    }
}
