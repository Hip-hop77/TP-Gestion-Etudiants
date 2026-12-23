/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionetudiants;

import java.util.ArrayList;

public class GestionEtudiants {

    public static void rechercher(ArrayList<Etudiant> etudiants, String nom) {
        for (Etudiant e : etudiants) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                e.afficher();
                return;
            }
        }
        System.out.println("Etudiant introuvable");
    }

    public static void supprimer(ArrayList<Etudiant> etudiants, String nom) {
        for (int i = 0; i < etudiants.size(); i++) {
            if (etudiants.get(i).getNom().equalsIgnoreCase(nom)) {
                etudiants.remove(i);
                System.out.println("Etudiant supprime");
                return;
            }
        }
        System.out.println("Etudiant introuvable");
    }

    public static void main(String[] args) {

        ArrayList<Etudiant> etudiants = new ArrayList<>();

        etudiants.add(new Etudiant("Dupont", "Paul", 20));
        etudiants.add(new Etudiant("Martin", "Marie", 21));
        etudiants.add(new Etudiant("Durand", "Louis", 19));

        rechercher(etudiants, "Martin");

        supprimer(etudiants, "Dupont");

        System.out.println("Liste des etudiants :");

        for (Etudiant e : etudiants) {
            e.afficher();
        }
    }
}