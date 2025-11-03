
package fr.gaet.program1;

import java.util.Scanner;
import java.util.Arrays;

public class Choose {
    public static void choose(String[] args) {
        String[] things = {"pierre", "feuille", "ciseaux"};
        Scanner scan = new Scanner(System.in);

        System.out.println("Choisissez entre pierre [1], feuille [2] ou ciseaux [3] : ");
        String userChoice = scan.nextLine();
        String choicePeople = null;

        if (userChoice.matches("[1-3]")) {
            int index = Integer.parseInt(userChoice) - 1;
            choicePeople = things[index];
        } else {
            choicePeople = Arrays.stream(things)
                                 .filter(choice -> choice.equalsIgnoreCase(userChoice))
                                 .findFirst()
                                 .orElse(null);
        }

        System.out.println("Vous avez choisi : " + (choicePeople != null ? choicePeople : "Choix invalide."));
    }
}
