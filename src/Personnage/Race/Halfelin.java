package Personnage.Race;

import Personnage.Joueur;

public class Halfelin implements Race {

    @Override
    public void appliquerBonus(Joueur joueur) {
        // Augmenter la dextérité du joueur de 4 points
        joueur.setDexterite(joueur.getDexterite() + 4);

        // Augmenter la vitesse du joueur de 2 points
        joueur.setVitesse(joueur.getVitesse() + 2);
    }

    @Override
    public String getNom(){
        return "Halfelin";
    }
}
