package equipement;

import personnage.Joueur;

public interface Equipement
{
    String getNom();
    String getType();
    void appliquerEffet(Joueur joueur);
    void retirerEffet(Joueur joueur);
    String getStats();
}
