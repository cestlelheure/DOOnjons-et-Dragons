package Personnage.Race;

import Personnage.Joueur;

public interface Race {

    void appliquerBonus(Joueur joueur);

    String getNom();

}
