/**
 * 
 */
package how2createdefaultpackage;
import java.util.Scanner;
/**
 * 
 */
public class SimpleProblems {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter a word and I will tell you whether or not it is a palindrome.");
		System.out.println(isPalindrome(scan.nextLine()));
		System.out.println("Enter a number and I will find its factorial.");
		System.out.println(factorial(scan.nextInt()));
	}
	public static boolean isPalindrome(String s) {
		for (int i = 0; i < s.length()/2; i++) {
			if (s.charAt(i) != (s.charAt(s.length() - (i + 1)))) {
				return false;
			}
		}
		return true;
	}
	public static boolean isPalindrome2(String s) { //While loop practice
		int i = 0;
		while (i < s.length()/2) {
			if (s.charAt(i) != (s.charAt(s.length() - (i + 1)))) {
				return false;
			}
			i++;
		}
		return true;
	}
	public static int factorial(int i) { //Plug in any number greater than 32.
		if (i == 0)
			return 1;
		return i * factorial(i-1);
	}
	public static int factorial2(int i) {//While loop practice
		if (i == 0)
			return 1;
		int n = 1;
		while (i > 1) {
			n *= i--;
		}
		return n;
	}
}
