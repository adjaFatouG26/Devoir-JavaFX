package com.example.panierclient.model;

public class LignePanier {

    private Produit produit;
    private int quantity;

    public LignePanier(Produit produit, int quantity) {
        this.produit = produit;
        this.quantity = quantity;
    }

    public double calculTotal() {
        return produit.getPrixUnitaire() * quantity;
    }
}