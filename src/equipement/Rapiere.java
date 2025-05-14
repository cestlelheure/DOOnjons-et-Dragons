package equipement;

import jeu.Des;

public class Rapiere extends Arme{

    public Rapiere() {
        super("Rapière", Des.lancer1D8(), 1);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = false;
    }
}
