package fr.gaet.program1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Boolean isWritting = true;
        ArrayList<Integer> array = new ArrayList<>();
        while (isWritting) {
            int element = TableASC.boucleAS(null);
            array.add(element); // Ajoute l'élément à la liste
            System.out.println("Valeur ASCII retournée : " + element);
            System.out.println("Voulez-vous continuer ? (o/n)");
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            String réponse = scanner.nextLine();
            if (réponse.equalsIgnoreCase("n")) {
                isWritting = false;
            } else {
                System.out.println("Continuons...");
            }
        }
        System.out.println("Toutes les valeurs ASCII saisies : " + array);
    }
}