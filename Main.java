package gestionMagasin;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Magasin magasin = new Magasin();
        magasin.ajouterProduit(new Produit(1, "Clavier", 25.0, 10));
        magasin.ajouterProduit(new Produit(2, "Souris", 15.0, 20));
        magasin.ajouterProduit(new Produit(3, "Ecran", 150.0, 5));

        Client client = new Client(1, "Dupont", "dupont@mail.com");
        Panier panier = new Panier();
        int numCommande = 1;
        int choix = 0;

        while (choix != 5) {
            System.out.println("--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1 -> magasin.afficherProduitsDisponibles();
                case 2 -> {
                    System.out.println("Nom du produit :");
                    Produit p = magasin.trouverProduitParNom(sc.nextLine());
                    if (p == null) {
                        System.out.println("Produit introuvable");
                    } else {
                        panier.ajouterProduit(p);
                    }
                }
                case 3 -> {
                    panier.afficherPanier();
                    System.out.println("Total : " + panier.calculerTotal() + " euros");
                }
                case 4 -> {
                    Commande commande = new Commande(numCommande, client, panier);
                    commande.afficherDetailsCommande();
                    numCommande++;
                    panier = new Panier();
                }
                case 5 -> System.out.println("Au revoir");
            }
        }
    }
}
