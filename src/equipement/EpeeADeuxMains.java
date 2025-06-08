package equipement;

public class EpeeADeuxMains extends Arme{
    public EpeeADeuxMains() {
        super("Épée à deux mains", "2d6", 1);
        this.estArmeDeGuerre = true;
        this.estArmeDistance = false;
    }
}