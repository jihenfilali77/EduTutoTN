package com.edututotn.models;

public class Tuteur extends Utilisateur {
    private String specialite;
    private double tarifHoraire;
    private double noteMoyenne;

    // Membre 2 : Recherche multicritères
    public void afficherProfil() {
        System.out.println("[Siwar - Recherche] Tuteur: " + specialite + " | Tarif: " + tarifHoraire + " DT/h | Note: " + noteMoyenne + "/5");
    }

    // Getters et Setters
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String sp) { this.specialite = sp; }
    public double getTarifHoraire() { return tarifHoraire; }
    public void setTarifHoraire(double th) { this.tarifHoraire = th; }
}
