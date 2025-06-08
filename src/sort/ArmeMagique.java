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
                "(les bonus peuvent se cumuler).";
    }

    @Override
    public String lancer(Joueur lanceur, List<Personnage> cible) {
        /*if (cible.size() != getNombreCiblesRequises()) {
            return "Le sort Arme Magique nécessite une seule cible.";
        }
        Personnage personnageCible = cible.get(0);
        if (!estCibleValide(personnageCible)) {
            return "La cible n'est pas valide pour le sort Arme Magique.";
        }
        // On cherche une arme détenue par le personnage (équipée ou non)
        var armes = personnageCible.getInventaire();
        if (armes == null || armes.isEmpty()) {
            return personnageCible.getNom() + " ne possède pas d'arme à améliorer.";
        }
        // On améliore la première arme trouvée
        var arme = armes.get(0);
        arme.ajouterBonusAttaque(1);
        arme.ajouterBonusDegats(1);
        return personnageCible.getNom() + " a amélioré son arme " + arme.getNom() + ".";*/
        return "";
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
