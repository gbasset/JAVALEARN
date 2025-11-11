package fr.gaet.program1;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
    			Day currentDay = Day.Midi;
    			
		switch (currentDay) {
			case Matin:
				System.out.println("Good morning!, il est " + currentDay.getHour() + " heures." + " " + currentDay.getMessage());
				break;
			case Midi:
				System.out.println("Good noon! , il est " + currentDay.getHour() + " heures." + " " + currentDay.getMessage().toUpperCase());
				break;
			case Aprèsmidi:
				System.out.println("Good afternoon!, il est " + currentDay.getHour() + " heures." + " " + currentDay.getMessage());
				break;
			case Soir:
				System.out.println("Good evening!, il est " + currentDay.getHour() + " heures." + " " + currentDay.getMessage());
				break;
			case Nuit:
				System.out.println("Good night!, il est " + currentDay.getHour() + " heures." + " " + currentDay.getMessage());
				break;
			default:
				System.out.println("Hello!");
				break;
		}
    }
    
}
