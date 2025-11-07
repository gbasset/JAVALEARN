package fr.gaet.program1;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
    	Apple apple = new Apple("Apple");
    	PineApple pineApple = new PineApple("PineApple");
    	apple.info();
		apple.taste();
    pineApple.info();
    pineApple.taste();
	}
}
