package personnage.race;

import personnage.Joueur;

public class Elfe implements Race {

    @Override
    public void appliquerBonus(Joueur joueur) {
        // Augmenter la dextérité du joueur de 6 points
        joueur.setDexterite(joueur.getDexterite() + 6);
    }

    @Override
    public String getNom(){
        return "Elfe";
    }


}
