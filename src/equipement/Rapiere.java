package equipement;

public class Rapiere extends Arme{

    public Rapiere() {
        super("Rapière", "1d8", 1);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = false;
    }
}
