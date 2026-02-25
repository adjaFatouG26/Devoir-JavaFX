package com.example.panierclient.controller;

import com.example.panierclient.model.Panier;
import com.example.panierclient.model.Produit;

public class PanierController {

    private Panier panier = new Panier();

    public void ajouterProduit() {

        Produit produit = new Produit(1,"Ordinateur",500000);

        panier.ajouterProduit(produit,1);

        System.out.println("Produit ajouté au panier");

    }

}