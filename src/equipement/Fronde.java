package equipement;

public class Fronde extends Arme{
    public Fronde() {
        super("Fronde", "1d4", 6);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = true;
    }
}
