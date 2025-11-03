package fr.gaet.program1;

import java.util.Scanner;

public class Achat {
	String pdt;
	float prix;
	int qte;
	Scanner lectureClavier = new Scanner(System.in);
	
	public Achat() {
		System.out.print("Entrez le nom du produit : ");
		pdt = lectureClavier.next();
		System.out.print("Entrez le prix du produit : ");
		prix = lectureClavier.nextFloat();
		System.out.print("Entrez la quantité achetée : ");
		qte = lectureClavier.nextInt();
		System.out.println("Produit : " + pdt + ", Prix unitaire : " + prix + ", Quantité : " + qte);
		float total = prix * qte;
		System.out.println("Le montant total de l'achat est : " + total + " euros.s");
	}
}