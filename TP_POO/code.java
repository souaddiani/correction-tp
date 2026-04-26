
// EXERCICE 1.1 - Système de gestion d'animaux dans un zoo

// 1. Classe abstraite Animal
abstract class Animal {
    private String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    // Méthode abstraite à implémenter dans les sous-classes
    public abstract void faireDuBruit();
}

// 2. Classe Mammifere héritant d'Animal
class Mammifere extends Animal {
    public Mammifere(String nom) {
        super(nom);
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " grogne.");
    }
}

// 3. Classe Oiseau héritant d'Animal
class Oiseau extends Animal {
    public Oiseau(String nom) {
        super(nom);
    }

    @Override
    public void faireDuBruit() {
        System.out.println(getNom() + " chante.");
    }

    // Question 5 : Méthode voler() ajoutée
    public void voler() {
        System.out.println("L'oiseau vole.");
    }
}

// 4. Classe principale avec polymorphisme
class Zoo {
    public static void main(String[] args) {
        Animal tigre = new Mammifere("Tigre");
        Animal perroquet = new Oiseau("Perroquet");

        tigre.faireDuBruit();      // Sortie : "Tigre grogne."
        perroquet.faireDuBruit();  // Sortie : "Perroquet chante."

        // Question 6 : Cast de perroquet en Oiseau pour appeler voler()
        Oiseau perroquetOiseau = (Oiseau) perroquet;
        perroquetOiseau.voler();   // Sortie : "L'oiseau vole."

        // Alternative directe :
        // new Oiseau("Perroquet").voler();
    }
}


// EXERCICE 1.2 - Système de gestion des véhicules

// 1. Classe abstraite Vehicule
abstract class Vehicule {
    private String marque;
    private String modele;
    private int annee;

    public Vehicule(String marque, String modele, int annee) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
    }

    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public int getAnnee()     { return annee; }

    // Méthode abstraite
    public abstract void afficherDetails();

    // Question 5 : Méthode concrète demarrer()
    public void demarrer() {
        System.out.println("Le véhicule démarre.");
    }
}

// 2. Classe Voiture héritant de Vehicule
class Voiture extends Vehicule {
    private int nombreDePortes;

    public Voiture(String marque, String modele, int annee, int nombreDePortes) {
        super(marque, modele, annee);
        this.nombreDePortes = nombreDePortes;
    }

    @Override
    public void afficherDetails() {
        demarrer(); // Question 5 : appel de demarrer()
        System.out.println("Voiture: " + getMarque() + " " + getModele()
                + " (" + getAnnee() + "), Portes: " + nombreDePortes);
    }
}

// 3. Classe Camion héritant de Vehicule
class Camion extends Vehicule {
    private double capaciteDeCharge;

    public Camion(String marque, String modele, int annee, double capaciteDeCharge) {
        super(marque, modele, annee);
        this.capaciteDeCharge = capaciteDeCharge;
    }

    @Override
    public void afficherDetails() {
        demarrer(); // Question 5 : appel de demarrer()
        System.out.println("Camion: " + getMarque() + " " + getModele()
                + " (" + getAnnee() + "), Capacité: " + capaciteDeCharge + " tonnes");
    }
}

// Question 6 : Nouvelle classe Moto héritant de Vehicule
class Moto extends Vehicule {
    private String typeDeGuidon;

    public Moto(String marque, String modele, int annee, String typeDeGuidon) {
        super(marque, modele, annee);
        this.typeDeGuidon = typeDeGuidon;
    }

    @Override
    public void afficherDetails() {
        demarrer();
        System.out.println("Moto: " + getMarque() + " " + getModele()
                + " (" + getAnnee() + "), Guidon: " + typeDeGuidon);
    }
}

// 4. Classe principale
class GestionTransport {
    public static void main(String[] args) {
        Vehicule maVoiture  = new Voiture("Toyota", "Corolla", 2021, 4);
        Vehicule monCamion  = new Camion("Volvo", "FMX", 2019, 12.5);
        Vehicule maMoto     = new Moto("Honda", "CB500", 2022, "Sport");

        maVoiture.afficherDetails();
        System.out.println("---");
        monCamion.afficherDetails();
        System.out.println("---");
        maMoto.afficherDetails();
    }
}

// EXERCICE 1.3 - Système de gestion des comptes bancaires

// 1. Classe de base CompteBancaire
class CompteBancaire {
    private String numeroCompte;
    protected double solde;

    public CompteBancaire(String numeroCompte, double soldeInitial) {
        this.numeroCompte = numeroCompte;
        this.solde = soldeInitial;
    }

    public String getNumeroCompte() { return numeroCompte; }
    public double getSolde()        { return solde; }

    // Méthode pour déposer de l'argent
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + montant + " € effectué. Solde : " + solde + " €");
        } else {
            System.out.println("Montant invalide pour le dépôt.");
        }
    }

    // Méthode pour retirer de l'argent avec vérification du solde
    public void retirer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide pour le retrait.");
        } else if (montant > solde) {
            System.out.println("Solde insuffisant. Retrait refusé.");
        } else {
            solde -= montant;
            System.out.println("Retrait de " + montant + " € effectué. Solde : " + solde + " €");
        }
    }
}

// 2. Classe CompteEpargne héritant de CompteBancaire
class CompteEpargne extends CompteBancaire {

    public CompteEpargne(String numeroCompte, double soldeInitial) {
        super(numeroCompte, soldeInitial);
    }

    // Méthode pour calculer et ajouter les intérêts
    public void calculerInterets(double taux) {
        double interets = getSolde() * taux / 100;
        solde += interets;
        System.out.println("Intérêts calculés au taux de " + taux + "% : +"
                + interets + " €. Nouveau solde : " + solde + " €");
    }
}

// 3. Classe CompteCourant héritant de CompteBancaire
class CompteCourant extends CompteBancaire {

    public CompteCourant(String numeroCompte, double soldeInitial) {
        super(numeroCompte, soldeInitial);
    }
}

// 4. Classe principale Banque
class Banque {
    public static void main(String[] args) {
        System.out.println("=== Compte Courant ===");
        CompteCourant cc = new CompteCourant("CC-001", 500.0);
        cc.deposer(200.0);
        cc.retirer(100.0);
        cc.retirer(800.0); // Solde insuffisant

        System.out.println("\n=== Compte Épargne ===");
        CompteEpargne ce = new CompteEpargne("CE-001", 1000.0);
        ce.deposer(500.0);
        ce.calculerInterets(3.5); // 3.5% d'intérêts
        ce.retirer(200.0);
    }
}
