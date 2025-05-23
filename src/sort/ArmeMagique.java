package sort;

import personnage.Joueur;
import personnage.Personnage;
import java.util.List;
public class ArmeMagique implements Sort{
    @Override
    public String getNom() {
        return "Arme Magique";
    }

    @Override
    public String getDescription() {
        return "le personnage détenteur du pouvoir peut choisir une arme détenue par " +
                "un personnage (mais pas forcément équipée) à améliorer. L'arme gagne alors " +
                "un bonus de 1 lors des jets d'attaque et de 1 lors des jets de dégâts " +
                "(les bonus peuvent se cumuler). Les personnages de classe Clerc peuvent " +
                "lancer le sort Guérison. Les magiciens peuvent lancer n'importe quel sort.";
    }

    @Override
    public String lancer(Joueur lanceur, List<Personnage> cible) {
        if (cible.size() != getNombreCiblesRequises()) {
            return "Le sort Arme Magique nécessite une seule cible.";
        }
        Personnage personnageCible = cible.get(0);
        if (!estCibleValide(personnageCible)) {
            return "La cible n'est pas valide pour le sort Arme Magique.";
        }
        // Logique pour améliorer l'arme du personnageCible
        // Exemple : personnageCible.ameliorerArme();
        return personnageCible.getNom() + " a amélioré son arme.";
    }

    @Override
    public boolean estCibleValide(Personnage cible) {
        return cible != null && cible.getPosition() != null;
    }

    @Override
    public int getNombreCiblesRequises() {
        return 1;
    }
}
