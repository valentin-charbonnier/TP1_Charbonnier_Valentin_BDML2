package gestionMagasin;

import java.util.ArrayList;

public class Commande {

    private int idCommande;
    private Client client;
    private ArrayList<Produit> produitsCommandes;
    private double total;

    public Commande(int idCommande, Client client, Panier panier) {
        this.idCommande = idCommande;
        this.client = client;
        this.produitsCommandes = panier.getProduits();
        this.total = panier.calculerTotal();
    }

    public void afficherDetailsCommande() {
        System.out.println("Commande " + idCommande);
        client.afficherDetails();
        for (Produit p : produitsCommandes) {
            p.afficherDetails();
        }
        System.out.println("Total : " + total + " euros");
    }
}
