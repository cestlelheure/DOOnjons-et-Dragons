package personnage.race;

import personnage.Joueur;

public interface Race {

    void appliquerBonus(Joueur joueur);

    String getNom();

}
