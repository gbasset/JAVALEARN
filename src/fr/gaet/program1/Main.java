package fr.gaet.program1;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
    		ArrayList<String> days = new ArrayList<>();
    		days.add("Matin");
    		days.add("Midi");
    		days.add("Aprèsmidi");
    		days.add("Soir");
    		days.add("Nuit");
    		
    		LocalDateTime now = LocalDateTime.now();
    		int hour = now.getHour();
    		
    		

    		String period;
    		 if (hour >= 5 && hour < 12) {
    	            period = days.get(0); 
    	        } else if (hour >= 12 && hour < 14) {
    	            period = days.get(1);
    	        } else if (hour >= 14 && hour < 17) {
    	            period = days.get(3); 
    	        } else if (hour >= 17 && hour < 21) {
		            period = days.get(4); 
		        } else if (hour >= 21 || hour < 5) {
		            period = days.get(5); 
		        }
    	        else {
    	            period = days.get(0);
    	        }
     		System.out.println("Il est actuellement :" + hour + " h" + " "+  now.getMinute()+ "  nous sommes le " + period.toLowerCase() + "\n");
    		
    		
    }
    
}
