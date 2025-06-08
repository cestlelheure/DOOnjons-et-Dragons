package equipement;

public class Baton extends Arme{
    public Baton() {
        super("Bâton", "1d6", 1);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = false;
    }
}
