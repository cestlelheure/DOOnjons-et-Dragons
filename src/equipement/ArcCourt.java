package equipement;

import jeu.Des;

public class ArcCourt extends Arme{
    public ArcCourt() {
        super("Arc court", Des.lancer1D4(), 16);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = true;
    }
}
