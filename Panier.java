package gestionMagasin;

import java.util.ArrayList;

public class Panier {

    private ArrayList<Produit> produits = new ArrayList<>();

    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    public void supprimerProduit(Produit produit) {
        produits.remove(produit);
    }

    public void afficherPanier() {
        for (Produit p : produits) {
            p.afficherDetails();
        }
    }

    public double calculerTotal() {
        double total = 0;
        for (Produit p : produits) {
            total = total + p.getPrix();
        }
        return total;
    }

    public ArrayList<Produit> getProduits() {
        return produits;
    }
}
