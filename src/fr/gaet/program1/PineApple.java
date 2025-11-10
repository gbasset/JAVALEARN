package fr.gaet.program1;

public class PineApple extends Fruit implements PeelFruit {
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

	@Override
	public boolean peel() {
		return true;
	}

	@Override
	public String getSkinType() {
		return "Rough and spiky";
	}
	

}
