package com.edututotn.models;

public class Matiere {
    private int id;
    private String nom;
    private String niveau; // ex: Licence, Master

    // Membre 2 : Utilisé pour la recherche par matière
    public void afficherMatiere() {
        System.out.println("Matière: " + nom + " (" + niveau + ")");
    }

    // Getters et Setters (Squelette V1)
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
