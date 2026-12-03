package gestionMagasin;

import java.util.ArrayList;

public class Magasin {

    private ArrayList<Produit> produits = new ArrayList<>();

    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    public void afficherProduitsDisponibles() {
        for (Produit p : produits) {
            p.afficherDetails();
        }
    }

    public Produit trouverProduitParNom(String nom) {
        for (Produit p : produits) {
            if (p.getNom().equals(nom)) {
                return p;
            }
        }
        return null;
    }
}
