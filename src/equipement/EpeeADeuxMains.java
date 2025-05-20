package equipement;

import jeu.Des;

public class EpeeADeuxMains extends Arme{
    public EpeeADeuxMains() {
        super("Épée à deux mains", Des.lancer2D6(), 1);
        this.estArmeDeGuerre = true;
        this.estArmeDistance = false;
    }
}