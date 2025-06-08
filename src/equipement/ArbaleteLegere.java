package equipement;

public class ArbaleteLegere extends Arme{
    public ArbaleteLegere() {
        super("Arbalète légère", "1d8",16);
        this.estArmeDeGuerre = false;
        this.estArmeDistance = true;
    }
}
