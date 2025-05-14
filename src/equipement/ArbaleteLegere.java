package equipement;

import jeu.Des;

public class ArbaleteLegere extends Arme{
    public ArbaleteLegere() {
        super("Arbalète légère", Des.lancer1D8(),16);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = true;
    }
}
