package fr.gaet.program1;

public class Random {
	public static int getRandom() {
		int max = 100;
		int min = 1;
		return (int) (Math.random() * (max - min + 1)) + min;
	}

}
