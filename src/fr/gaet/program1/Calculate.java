package fr.gaet.program1;

public class Calculate {
	double x = 4, y =2;

	public double racineCarree(double a) {
		return Math.sqrt(a);
	}

	public double puissance(double a, double b) {
		return Math.pow(a, b);
	}
	public void afficher() {
	System.out.println("La racine carrée de " + x + " est : " + racineCarree(x));
	}

}