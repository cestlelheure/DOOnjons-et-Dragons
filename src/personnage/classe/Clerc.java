package personnage.classe;

import equipement.Equipement;
import equipement.*;
import personnage.Joueur;
import sort.Guerison;

import java.util.List;

public class Clerc implements Classe{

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

    @Override
    public void initialiserSorts(Joueur joueur) {
        joueur.getSorts().add(new Guerison());
    }
}
