package personnage;

import personnage.classe.Classe;
import equipement.*;
import personnage.race.Race;
import jeu.Des;
import sort.Sort;

import java.util.*;

public class Joueur extends Personnage {
    private final Race race;
    private final Classe classe;
    private List<Equipement> inventaire;
    private Map<String, Equipement> equipementPorte;
    private List<Sort> m_sortsConnus;

    public Joueur(String nom, Race race, Classe classe) {
        super();
        this.setNom(nom);
        this.race = race;
        this.classe = classe;
        this.inventaire = new ArrayList<>();
        this.equipementPorte = new HashMap<>();

        this.setPV(classe.getPointsDeVieBase());
        this.setPVMax(classe.getPointsDeVieBase());
        this.setForce(Des.lancer4D4() + 3);
        this.setDexterite(Des.lancer4D4() + 3);
        this.setVitesse(Des.lancer4D4() + 3);
        this.setInitiative(Des.lancer4D4() + 3);
        race.appliquerBonus(this);
        classe.initialiserEquipement(this);
    }

    public void equiper(Equipement equipement) {
        String type = equipement.getType();
        if (equipementPorte.containsKey(type)) {
            Equipement ancien = equipementPorte.get(type);
            ancien.retirerEffet(this);
        }
        equipementPorte.put(type, equipement);
        equipement.appliquerEffet(this);
    }

    public void ramasserEquipement(Equipement equipement) {
        inventaire.add(equipement);
    }

    public int attaquer(Monstre cible) {
        Scanner scanner = new Scanner(System.in);
        if(this.getArme() == null){
            System.out.println("Vous n'avez pas d'arme équipée pour attaquer " + cible.getNom() + ".");
            return 0;
        }
        if(this.getPosition().distanceDe(cible.getPosition()) > this.getPortee()){
            System.out.println("Vous êtes trop loin pour attaquer " + cible.getNom() + ".");
            return 0;
        }
        System.out.println("Lancer un dé de 20 (appuyez sur n'importe quelle touche)");
        scanner.nextLine();
        int degats = Des.lancer1D20();
        System.out.println("Vous avez fait " + degats);
        if(!estDistance()){
            System.out.print("Votre attaque est de " + degats + "+");
            degats += this.getForce();
            System.out.println(this.getForce() + "(force) = " + degats);
        }
        else{
            System.out.print("Votre attaque est de " + degats + "+");
            degats += this.getDexterite();
            System.out.println(this.getDexterite() + "(dextérité) = " + degats);
        }

        if(degats > cible.getClasseArmure()){
            System.out.println("Votre attaque perce l'armure de " + cible.getNom() + "(" + cible.getClasseArmure() + ").");
            System.out.println("Lancez " + this.getArme().getDegats() + " pour infliger des dégâts (appuyez sur n'importe quelle touche)");
            scanner.nextLine();
            degats = this.utiliserArme();
            System.out.println(cible.getNom() + " subit " + degats + " dégâts !");
            cible.recevoirDegats(degats);
            if (!cible.estVivant()) {
                System.out.println(cible.getNom() + " est mort !");
            } else {

                System.out.println("Il lui reste " + cible.getPV() + " PV.");
            }
        }
        else{
            System.out.println("L'attaque a échoué, " + cible.getNom() + " n'a pas subi de dégâts.");
        }
        return 0;
    }

    public boolean estDistance(){
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Arme") && equipement instanceof Arme arme) {
                // ou un autre type selon ton modèle
                return arme.estArmeDistance();
            }
        }
        return false;
    }

    public List<String> getInventaireString() {
        List<String> noms = new ArrayList<>();
        for (Equipement e : inventaire) {
            noms.add(e.getNom() + " (" + e.getStats() + ")");
        }
        return noms;
    }

    public List<Equipement> getInventaire() {
        return new ArrayList<>(inventaire);
    }

    public Map<String, Equipement> getEquipementPorte() {
        return new HashMap<>(equipementPorte);
    }


    public int getPortee(){
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Arme") && equipement instanceof Arme arme) {
                return arme.getPortee();
            }
        }
        return 0;
    }

    @Override
    public int getClasseArmure() {
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Armure") && equipement instanceof Armure armure) {
                return armure.getClasseArmure();
            }
        }
        return 0;
    }

    public List<Sort> getSorts() {
        if (m_sortsConnus == null) {
            m_sortsConnus = new ArrayList<>();
            classe.initialiserSorts(this);
        }
        return m_sortsConnus;
    }

    public List<String> getSortsString(){
        if (m_sortsConnus == null) {
            m_sortsConnus = new ArrayList<>();
            classe.initialiserSorts(this);
        }
        List<String> noms = new ArrayList<>();
        for (Sort sort : m_sortsConnus) {
            noms.add(sort.getNom());
            System.out.println(sort.getNom());
        }
        return noms;
    }

    public Race getRace() {
        return this.race;
    }

    public Classe getClasse() {
        return this.classe;
    }

    public Arme getArme() {
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Arme") && equipement instanceof Arme arme) {
                return arme;
            }
        }
        return null;
    }

    public Armure getArmure() {
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Armure") && equipement instanceof Armure armure) {
                return armure;
            }
        }
        return null;
    }


    public String getArmeString() {
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Arme") && equipement instanceof Arme arme) {
                return arme.getNom();
            }
        }
        return null;
    }

    public String getArmureString() {
        for (Map.Entry<String, Equipement> entry : equipementPorte.entrySet()) {
            String type = entry.getKey();
            Equipement equipement = entry.getValue();

            if (type.equals("Armure") && equipement instanceof Armure armure) {
                return armure.getNom();
            }
        }
        return null;
    }

    public int utiliserArme(){
        int des = Integer.parseInt(this.getArme().getDegats().substring(0, 1));
        int faces = Integer.parseInt(this.getArme().getDegats().substring(2, 3));
        int resultat = Des.lancer(des, faces);
        return resultat;
    }
}