package fr.gaet.program1;

import java.util.Scanner;

public class Exo23 {
	public void exo23() {
		int X,Y;
		Scanner lectureClavier = new Scanner(System.in);
		System.out.print("entrez un chiffre");
		X = lectureClavier.nextInt();
		System.out.print("entrez un autre chiffre");
		Y = lectureClavier.nextInt();
		System.out.println("le resultat de " + X + " + " + Y + " est egal a " + (X+Y));

	}

}