package personnage.race;

import personnage.Joueur;

public class Humain implements Race {

    @Override
    public void appliquerBonus(Joueur joueur) {
        // Augmenter toutes les caractéristiques du joueur de 2 points
        joueur.setForce(joueur.getForce() + 2);
        joueur.setDexterite(joueur.getDexterite() + 2);
        joueur.setVitesse(joueur.getVitesse() + 2);
        joueur.setInitiative(joueur.getInitiative() + 2);

        // Augmenter également les PV de 2 points
        joueur.setPV(joueur.getPV() + 2);
    }

    @Override
    public String getNom(){
        return "Humain";
    }
}
