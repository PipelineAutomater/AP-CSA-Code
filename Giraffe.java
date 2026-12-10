/**
 * 
 */

/**
 * 
 */
public class Giraffe {
	private int height;
	private double wieght;
	public String color;
	private boolean isToy;
	
	public Giraffe() {
		color = "blue";
		isToy = true;
	}
	
	public Giraffe(String sColor) {
		color=sColor;
		isToy = true;
	}
	
	public int getHeight() {
		return height;
	}
	
	public void setHeight(int ht) {
		height = ht;
	}
	
	public void walk() {
		System.out.println("quietly walking");
	}
	
	public void eat() {
		System.out.println("chomp chomp");
	}
	
	public void sound() {
		System.out.println("Neighhh");
	}
}
