 package fr.gaet.program1;

public class Apple extends Fruit {
	
	public Apple(String name) {
		super(name); 
	}

	@Override
	public void taste() {
		System.out.println("The apple tastes sweet and crisp.");

	}

	@Override
	public int getSize() {
		return 1;
	}

	@Override
	public Boolean hasSeed() {

		return true;
	}

}
 