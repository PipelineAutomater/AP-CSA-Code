package RacecarTournamentSimulation;

public class Racecar {
	private int speed;
	private double price;
	private double maintenanceFee;
	
	public Racecar() {
		speed = (int)Math.random() * 81 + 120;
		price = speed * 1000;
	}
	
	public int getSpeed() {
		return speed;
	}
	
	public double getPrice() {
		return price;
	}
	
	public double getMaintenanceFee() {
		return maintenanceFee;
	}
	
	public String toString() {
		return "This is a $" + price + " car that can go " + speed + " miles per hour and costs $" + maintenanceFee + " to maintain.";
	}
	
	public void incrementMaintenanceFee() {
		maintenanceFee+=2;
	}
}
