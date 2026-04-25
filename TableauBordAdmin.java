package com.edututotn.models;

public class TableauBordAdmin {
    private int nbUtilisateurs;
    private int nbSeances;
    private double revenuTotal;

    // Membre 5 : Dashboard de suivi
    public void afficherStats() {
        System.out.println("=== [M5 - Dashboard Admin] ===");
        System.out.println("Total Utilisateurs: " + nbUtilisateurs);
        System.out.println("Séances réservées: " + nbSeances);
        System.out.println("Revenu généré: " + revenuTotal + " DT");
    }

    // Setters pour les tests
    public void setNbUtilisateurs(int n) { this.nbUtilisateurs = n; }
    public void setNbSeances(int s) { this.nbSeances = s; }
}