package Ex1;

public class Personne {

    private String nom;
    private String prenom;
    private int anNaissance;
    private static int nbPers = 0;

    public Personne(String nom, String prenom, int anNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.anNaissance = anNaissance;
        nbPers++;
        afficherNbPers();
    }

    public Personne(String prenom, int anNaissance) {
        this("Inconnu", prenom, anNaissance);
    }

    public Personne() {
        this("Potter", "Harry", 1980);
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAnNaissance() {
        return anNaissance;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAnNaissance(int anNaissance) {
        this.anNaissance = anNaissance;
    }

    public int calculerAge() {
        return 2026 - anNaissance;
    }

    public void afficherInfos() {
        System.out.println("Nom: " + nom);
        System.out.println("Prénom: " + prenom);
        System.out.println("Âge: " + calculerAge());
    }

    public void mange(String aliment) {
        System.out.println(nom + " " + prenom + " mange un/une " + aliment);
    }

    public static void afficherNbPers() {
        System.out.println("Nombre de personnes : " + nbPers);
    }

    public static boolean isBissextile(int annee) {
        return (annee % 4 == 0 && annee % 100 != 0) || annee % 400 == 0;
    }

    public static void afficherPremiers(int annee) {
        for (int i = 2; i <= annee; i++) {
            boolean premier = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    premier = false;
                }
            }
            if (premier) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static boolean isPalindrome(String mot) {
        String inverse = "";
        for (int i = mot.length() - 1; i >= 0; i--) {
            inverse = inverse + mot.charAt(i);
        }
        return inverse.equalsIgnoreCase(mot);
    }

    public static void main(String[] args) {
        Personne personne1 = new Personne("Dupont", "Jean", 2004);
        Personne personne2 = new Personne("anna", 2002);
        Personne personne3 = new Personne();

        System.out.println(personne1.getNom());
        System.out.println(personne2.getPrenom());
        System.out.println(personne3.getAnNaissance());

        personne1.setPrenom("Jacques");
        personne1.setAnNaissance(1991);
        personne3.setNom("Granger");

        personne1.mange("Sandwich");
        System.out.println(personne2.calculerAge());

        personne1.afficherInfos();
        personne2.afficherInfos();
        personne3.afficherInfos();

        System.out.println(isBissextile(personne3.getAnNaissance()));
        afficherPremiers(personne1.getAnNaissance());
        System.out.println(isPalindrome(personne2.getNom()));
        System.out.println(isPalindrome(personne2.getPrenom()));
        System.out.println(isPalindrome("" + personne2.getAnNaissance()));
    }
}
