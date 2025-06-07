package personnage.race;

import personnage.Joueur;

public interface Race {

    void appliquerBonus(Joueur joueur);

    String getNom();

    static Race fromString(String nom){
        return switch (nom.toLowerCase()) {
            case "nain" -> new Nain();
            case "humain" -> new Humain();
            case "halfelin" -> new Halfelin();
            case "elfe" -> new Elfe();
            default -> throw new IllegalArgumentException("Classe inconnue : " + nom);
        };
    }

}
