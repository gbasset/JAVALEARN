package fr.gaet.program1;

public class Player {
	private String name;
	private double health = 100.0;
	private double attack = 0.5;
	
	public Player(String name, double health, double attack) {
		this.setName(name);
		this.setHealth(health);
		this.setAttack(attack);
	}

	public String getName() {
		return name;
	}
 
	public void setName(String name) {
		this.name = name;
	}

	public double getHealth() {
		return health;
	}

	public void setHealth(double health) {
		this.health = health;
	}

	public double getAttack() {
		return attack;
	}

	public void setAttack(double attack) { 
		this.attack = attack;
	}
	public void takeDamage(double damage) {
		this.health -= damage;
		if (this.health < 0) {
			this.health = 0;
		}
	}
	
	
}
