package equipement;

import jeu.Des;

public class EpeeLongue extends Arme{
    public EpeeLongue() {
        super("Épée longue", Des.lancer1D8(), 1);
        this.estArmeDeGuerre = true;
        this.estArmeDistance = false;
    }
}
