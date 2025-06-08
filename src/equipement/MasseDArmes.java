package equipement;

public class MasseDArmes extends Arme{
    public MasseDArmes() {
        super("Masse d'armes", "1d6", 1);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = false;
    }
}
