/**
 * 
 */

/**
 * 
 */

import java.util.Scanner;

public class FitnessTracker {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("How many minutes have you exercised?");
		int minutesExercised = scanner.nextInt();
		System.out.println("You have exercised " + minutesExercised/60 + " hours and " + minutesExercised%60 + " minutes.");
		scanner.close();
	}

}
