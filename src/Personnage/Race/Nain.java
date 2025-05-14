package Personnage.Race;

import Personnage.Joueur;

public class Nain implements Race {

    @Override
    public void appliquerBonus(Joueur joueur) {
        // Augmenter la force du joueur de 6 points
        joueur.setForce(joueur.getForce() + 6);
    }

    @Override
    public String getNom(){
        return "Nain";
    }
}
