package fr.gaet.program1;

public class PineApple extends Fruit {
	public PineApple(String name) {
		super(name); 
	}

	@Override
	public void taste() {
		System.out.println("The pineapple tastes tangy and sweet.");
	}

	@Override
	public int getSize() {
		return 3; 
	}

	@Override
	public Boolean hasSeed() {
		return false;
	}

}
