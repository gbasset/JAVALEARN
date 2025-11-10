package fr.gaet.program1;

public class Kiwi extends Fruit implements PeelFruit {
	
	public Kiwi(String name) {
		super(name);
	}

	@Override
	public void taste() {
		
		System.out.println("The kiwi tastes tangy and sweet.");

	}

	@Override
	public int getSize() {
		System.out.println("Kiwi size is 2.");
		return 0;
	}

	@Override
	public Boolean hasSeed() {
		
		return null;
	}

	@Override
	public boolean peel() {
		return true;
	}

	@Override
	public String getSkinType() {
		return "Fuzzy brown skin";
	}

}
