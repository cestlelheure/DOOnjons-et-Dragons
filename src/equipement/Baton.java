package equipement;

import jeu.Des;

public class Baton extends Arme{
    public Baton() {
        super("Bâton", Des.lancer1D6(), 1);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = false;
    }
}
