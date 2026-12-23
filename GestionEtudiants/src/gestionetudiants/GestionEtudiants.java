/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestionetudiants;

import java.util.ArrayList;
import java.util.Scanner;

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

        Scanner sc = new Scanner(System.in);
        ArrayList<Etudiant> etudiants = new ArrayList<>();

        int choix;

        do {
            System.out.println("\n--- Gestion des etudiants ---");
            System.out.println("1. Ajouter un etudiant");
            System.out.println("2. Afficher les etudiants");
            System.out.println("3. Rechercher un etudiant");
            System.out.println("4. Supprimer un etudiant");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            if (!sc.hasNextInt()) {
                sc.nextLine();
                System.out.println("Choix invalide");
                choix = -1;
                continue;
            }

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Prenom : ");
                    String prenom = sc.nextLine();

                    System.out.print("Age : ");
                    if (!sc.hasNextInt()) {
                        sc.nextLine();
                        System.out.println("Age invalide");
                        break;
                    }

                    int age = sc.nextInt();
                    sc.nextLine();

                    etudiants.add(new Etudiant(nom, prenom, age));
                    System.out.println("Etudiant ajoute");
                    break;

                case 2:
                    for (Etudiant e : etudiants) {
                        e.afficher();
                    }
                    break;

                case 3:
                    System.out.print("Nom a rechercher : ");
                    rechercher(etudiants, sc.nextLine());
                    break;

                case 4:
                    System.out.print("Nom a supprimer : ");
                    supprimer(etudiants, sc.nextLine());
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide");
            }

        } while (choix != 0);

        sc.close();
    }
}