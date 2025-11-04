package fr.gaet.program1;

public class For {
    public static void boucleFor(String[] args) {
    	int value = 0;
        for(int i = 0; i < 10; i++) {
            System.out.println("Valeur de i : " + i);
            value += i;
        }
        System.out.println("Valeur finale : " + value);
    }
}