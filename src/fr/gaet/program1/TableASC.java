package fr.gaet.program1;

import java.util.Scanner;

public class TableASC {
	public static int boucleAS(String[] args) {
		System.out.println("Quel caractère recherchez vous ?");
		Scanner scanner = new Scanner(System.in);
		String caractère = scanner.nextLine();
		char charAt = caractère.charAt(0);
		int asciiValue = 0;
		 for (int i = 0; i < 256; i++) {
			 	            if (i == (int) charAt) {
	                System.out.println("Le caractère " + charAt + " a pour valeur ASCII : " + i);
	                asciiValue = i;
	            }
		 }
		 return charAt;
	}

}
 