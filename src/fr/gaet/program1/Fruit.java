package fr.gaet.program1;


public abstract class Fruit {
	private String name;
	
	public Fruit(String name2) {
		this.name = name2; 
	}
	public String getName() {
		return name;
	}  
	public abstract void taste();
	
	public abstract int getSize();
	
	public abstract Boolean hasSeed();
	
	public void info() {
		System.out.println("Fruit size: " + getSize() + ", Has seed: " + hasSeed() + ", Name: " + getName());
	} 
	
}
