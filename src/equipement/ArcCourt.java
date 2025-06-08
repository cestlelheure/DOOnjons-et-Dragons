package equipement;

public class ArcCourt extends Arme{
    public ArcCourt() {
        super("Arc court", "1d4", 16);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = true;
    }
}
