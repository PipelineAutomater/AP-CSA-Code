/**
 * 
 */

/**
 * 
 */

import java.util.Scanner;

public class Unit1_Part1_Test {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter a double number and I will return the first three digits after the decimal point with a space in between.");
		double input = obj.nextDouble();
		input *= 10;
		System.out.print((int)input % 10 + " ");
		input *= 10;
		System.out.print((int)input % 10 + " ");
		input *= 10;
		System.out.print((int)input % 10);
		obj.close();
	}

}
