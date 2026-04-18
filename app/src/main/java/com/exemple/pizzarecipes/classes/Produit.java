package com.exemple.pizzarecipes.classes;
public class Produit {
    private static long AUTO_ID = 1;

    private long id;
    private String nom;
    private double prix;
    private int image;
    private String duree;
    private String ingredients;
    private String description;
    private String etapes;
    public Produit(String nom, double prix, int image, String duree,
                   String ingredients, String description, String etapes) {
        this.id = AUTO_ID++;
        this.nom = nom;
        this.prix = prix;
        this.image = image;
        this.duree = duree;
        this.ingredients = ingredients;
        this.description = description;
        this.etapes = etapes;
    }

    // Getters et Setters
    public long getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public int getImageRes() { return image; }
    public void setImageRes(int imageRes) { this.image = imageRes; }
    public String getDuree() { return duree; }
    public void setDuree(String duree) { this.duree = duree; }
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getEtapes() { return etapes; }
    public void setEtapes(String etapes) { this.etapes = etapes; }

    @Override
    public String toString() {
        return nom + " - " + prix + " €";
    }
}