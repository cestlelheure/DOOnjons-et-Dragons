package personnage.classe;

import equipement.*;
import personnage.Joueur;

import java.util.List;

public class Roublard implements Classe{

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

    @Override
    public void initialiserSorts(Joueur joueur) {
    }
}
