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
    if(apple instanceof PeelFruit) {
		System.out.println("Apple can be peeled.");
	} else {
		System.out.println("Apple cannot be peeled.");
	}
	
    if(pineApple instanceof PeelFruit) {
    			System.out.println("PineApple can be peeled.");
    	}
    }
    
}
