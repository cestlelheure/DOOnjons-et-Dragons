package equipement;

public class EpeeLongue extends Arme{
    public EpeeLongue() {
        super("Épée longue", "1d8", 1);
        this.estArmeDeGuerre = true;
        this.estArmeDistance = false;
    }
}
