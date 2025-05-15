package equipement;

import personnage.Joueur;

public interface Equipement
{
    String getNom();
    TypeEquipement getType();
    void appliquerEffet(Joueur joueur);
    void retirerEffet(Joueur joueur);
}
