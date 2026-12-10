/**
 * 
 */
package how2createdefaultpackage;
import java.util.Scanner;
/**
 * 
 */
public class Intro2Loops {

	/**
	 * @param args
	 */
	public static Scanner input;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		input = new Scanner (System.in);
		//Do something
		String secret = "awesome";
		String userWord = "";
		while (!(userWord.equals(secret))) { // don't say !=
			System.out.print("Enter the secret word");
			userWord = input.nextLine();
		}
		System.out.println("You guessed the secret word");
		System.out.println("Enter a number and I will add up all the numbers from 0 to that number.");
		System.out.println(addNum());
		System.out.println("First, enter a String. Press Enter. Then enter the character whose first instance you want me to remove.");
		System.out.println(changeKeyEx(input.nextLine(), input.nextLine()));
		input.close();
	}
	public static int addNum () {
		int limit = Integer.parseInt(input.nextLine());
		int i = 0;
		int sum = 0;
		//It isn't necessary to use a loop.
		while (i <= limit) { //can't do <, have to have <= because you want it to add the last 100. In other words, you want it to be inclusive.
			sum += i;
			i++;
		}
		return sum;
	}
	public static String changeKey(String source, String c) { //No using loops
		try {
			return source.substring(0, source.indexOf(c)) + source.substring(source.indexOf(c) + c.length());
		} catch (Exception e) {
			return source; 
		}
	}
	public static String changeKeyEx(String source, String c) {
		while (source.contains(c)) {
			source = changeKey(source, c);
		}
		return source;
	}
}