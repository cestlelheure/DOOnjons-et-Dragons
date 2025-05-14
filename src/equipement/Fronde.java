package equipement;

import jeu.Des;

public class Fronde extends Arme{
    public Fronde() {
        super("Fronde", Des.lancer1D4(), 6);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = true;
    }
}
