package jeu;

public class Des {

    public static int lancer(int nbDes, int nbFaces) {
        int total = 0;
        for (int i = 0; i < nbDes; i++) {
            total += (int) (Math.random() * nbFaces) + 1;
        }
        return total;
    }

    public static int lancer1D20() {
        return lancer(1, 20);
    }
    public static int lancer4D4() {
        return lancer(4, 4);
    }
    public static int lancer1D6() {
        return lancer(1, 6);
    }
    public static int lancer1D8() {
        return lancer(1, 8);
    }
    public static int lancer1D4() {
        return lancer(1, 4);
    }
    public static int lancer1D10() {
        return lancer(1, 10);
    }
    public static int lancer2D6() {
        return lancer(2, 6);
    }

}
