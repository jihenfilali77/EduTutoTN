package com.edututotn.models;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== EduTuto TN - Prototype Sprint 1 ===\n");

        // 1. Test Jihen (Membre 1)
        Apprenant jihen = new Apprenant();
        jihen.sInscrire();

        // 2. Test Siwar (Membre 2)
        Tuteur t = new Tuteur();
        t.setSpecialite("Java & BI");
        t.setTarifHoraire(25.0);
        t.afficherProfil();

        // 3. Test Admin (Membre 5)
        TableauBordAdmin admin = new TableauBordAdmin();
        admin.setNbUtilisateurs(150);
        admin.setNbSeances(45);
        admin.afficherStats();

        System.out.println("\n--- Sprint 1 OK! Architecture Java validée. ---");
    }
}