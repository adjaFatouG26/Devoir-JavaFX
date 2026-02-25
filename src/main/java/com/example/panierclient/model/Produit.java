package com.example.panierclient.model;

public class Produit {

    private int id;
    private String nom;
    private double prixUnitaire;

    public Produit(int id, String nom, double prixUnitaire) {
        this.id = id;
        this.nom = nom;
        this.prixUnitaire = prixUnitaire;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

}