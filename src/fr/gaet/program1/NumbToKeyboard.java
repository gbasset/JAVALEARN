package fr.gaet.program1;



public class NumbToKeyboard {
	public static void readLineFromKeyboard() throws java.io.IOException {
		System.out.println("Enter a line: ");
		System.out.println("La touche entrée est pressée pour terminer la saisie.");
	    String tmp = "";
	    int valeur;
	    char C = '\0';
	    while (C != '\n') {
	        C = (char) System.in.read();
	        if(C != '\r' && C != '\n')tmp += C;
	    }
	    valeur =  Integer.parseInt(tmp);
	    System.out.println("Vous avez saisi le nombre : " + valeur);
	    
	}
	

}