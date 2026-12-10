/**
 * 
 */

/**
 * 
 */
public class MinutesToHoursAndMinutes {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int minutes = 1000;
		int hours = minutes/60;
		int remainderMinutes = minutes%60;
		
		System.out.println("The number of hours and minutes in " + minutes + " is " + hours + " hours and " + remainderMinutes + " minutes.");
	}

}
