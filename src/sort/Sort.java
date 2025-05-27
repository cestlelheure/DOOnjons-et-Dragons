package sort;

import jeu.Donjon;
import personnage.Joueur;
import personnage.Personnage;
import personnage.classe.Classe;

import  java.util.List;

public interface Sort {
    String getNom();
    String getDescription();
    String lancer(Joueur lanceur, List<Personnage> cible);
    boolean estCibleValide(Personnage cible);
    int getNombreCiblesRequises();
}
