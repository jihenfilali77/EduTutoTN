package com.edututotn.models;

public class Seance {
    private String date;
    private String matiere;
    private String statut;

    // Membre 3 : Réservation avec calendrier
    public void reserver() {
        this.statut = "Confirmée";
        System.out.println("Séance réservée pour la matière : " + matiere);
    }
}