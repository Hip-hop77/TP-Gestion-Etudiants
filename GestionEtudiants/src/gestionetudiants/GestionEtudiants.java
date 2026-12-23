/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionetudiants;

import java.util.ArrayList;

public class GestionEtudiants {

    public static void main(String[] args) {

        ArrayList<Etudiant> etudiants = new ArrayList<>();

        etudiants.add(new Etudiant("Dupont", "Paul", 20));
        etudiants.add(new Etudiant("Martin", "Marie", 21));
        etudiants.add(new Etudiant("Durand", "Louis", 19));

        System.out.println("Liste des etudiants :");

        for (Etudiant e : etudiants) {
            e.afficher();
        }
    }
}