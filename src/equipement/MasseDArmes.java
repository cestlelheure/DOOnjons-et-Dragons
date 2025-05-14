package equipement;

import jeu.Des;

public class MasseDArmes extends Arme{
    public MasseDArmes() {
        super("Masse d'armes", Des.lancer1D6(), 1);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = false;
    }
}
