package fr.gaet.program1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Main {
    static Random random = new Random();
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;
        while (playAgain) {
            System.out.println("Trouvez le nombre mystère entre 1 et 100");
            boolean isPlaying = true;
            ArrayList<Integer> arrayOfTry = new ArrayList<>();
            int mysterNb = random.nextInt(100) + 1;
            while (isPlaying) {
                int response = scanner.nextInt();
                if (response != mysterNb) {
                    arrayOfTry.add(response);
                    System.out.println("oups essayez encore un autre nombre...");
                    if (mysterNb > response) {
                        System.out.println("c'est plus !"  );
                    } else {
                        System.out.println("c'est moins !");
                    }
                } else {
                    System.out.println("Vous avez gagné il s'agit de " + mysterNb + " bravo !!");
                    System.out.println("Vous avez essayé " + (arrayOfTry.size() + 1)+" fois");
                    System.out.println("Vos essais " + arrayOfTry);
                    isPlaying = false;
                }
            }
            scanner.nextLine(); 
            System.out.println("Appuyez sur Entrée pour recommencer, ou tapez une touche pour quitter");
            String choice = scanner.nextLine();
            if (!choice.isEmpty()) {
                playAgain = false;
            }
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }

        }
        scanner.close();
    }
}