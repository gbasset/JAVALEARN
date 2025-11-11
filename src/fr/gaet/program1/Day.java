package fr.gaet.program1;

public enum Day {
	Matin(8, "Morning"),
	Midi(12, "Noon"),
	Aprèsmidi(15, "Afternoon"),
	Soir(18, "Evening"),
	Nuit(21, "Night");
	
	private int hour;
	private String message;
	
	Day(int hour, String message) {
		this.hour = hour;
		this.message = message;
	}
	
	public int getHour() {
		return hour;
	}
	
	public String getMessage() {
		return message;
	}
	
	
}
