/**
 * 
 */
package how2createdefaultpackage;

import java.util.Scanner;

/**
 * 
 */
public class WhilePracticingFor {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int beg;
		int end;
		Scanner input = new Scanner(System.in);
		System.out.println("Is your input a palindrome?");
		System.out.println(isPalindrome(input.nextLine()));
		System.out.println("Enter the first number.");
		beg = Integer.parseInt(input.nextLine());
		System.out.println("Enter the last number.");
		end = Integer.parseInt(input.nextLine());
		oddsInTheRange(beg, end);
		System.out.println("Vowels Chasing Ps");
		System.out.println(vowelChasingPs(input.nextLine()));
		System.out.println("Enter some text and I wil find the longest streak.");
		System.out.println(LongestStreak(input.nextLine()));
		input.close();
	}
	
	public static boolean isPalindrome(String str) {
		for (int i = 0; i < str.length()/2; i++)
			if (!(str.substring(i, i + 1).equals(str.substring(str.length() - 1 - i, str.length() - i))))
				return false;
		return true;
	}
	
	public static void oddsInTheRange(int beg, int end) {
		for (int i = (beg % 2 == 0) ? beg + 1:beg; i <= end; i+=2)
			System.out.print((i == end || i == end-1) ? i + "\n": i + ", ");
	}
	
	public static int vowelChasingPs(String str) {
		int count = 0;
		for (int i = 0; i < str.length() - 2; i++)
			if (str.substring(i, i + 1).equalsIgnoreCase("p") && ((str.substring(i + 1, i + 2).equalsIgnoreCase("a")) || (str.substring(i + 1, i + 2).equalsIgnoreCase("e")) || (str.substring(i + 1, i + 2).equalsIgnoreCase("i")) || (str.substring(i + 1, i + 2).equalsIgnoreCase("o")) || (str.substring(i + 1, i + 2).equalsIgnoreCase("u"))))
				count++;
		return count;
	}
	
	public static String LongestStreak(String txt) {
		int streak = 1;
		int longestStreak = 1;
		char c = txt.charAt(0);
		char longestStreakChar = txt.charAt(0);
		for (int i = 1; i < txt.length(); i++) {
			if ((c == txt.charAt(i))) {
				streak++;
			} else {
				if (streak > longestStreak) {
					longestStreak = streak;
					longestStreakChar = txt.charAt(i - 1);
				}
				streak = 1;
			}
			if ((i == txt.length() - 1)) {
				if (streak > longestStreak) {
					longestStreak = streak;
					longestStreakChar = txt.charAt(i - 1);
				}
			}
			c = txt.charAt(i);
		}
		return "The letter " + longestStreakChar + " has the longest streak: " + longestStreak;
	}
}
