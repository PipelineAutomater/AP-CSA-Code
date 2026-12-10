package how2createdefaultpackage;

import java.util.Scanner;

public class FunctionPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DivisibleBy8();
	}
	
	public static void DivisibleBy8() {
		Scanner scanner = new Scanner (System.in);
		int limit = 373;
		int count = 0;
		for (int i = 0; i <= limit; i++) { //Can change the step to i = i + 2 if you want to figure out the odd numbers that are divisible by 8. You could also achieve the same result using i++, but it would do double computation, so it wouldn't be as efficient.
			if (i%8 == 0) {
				System.out.println(i + " is divisible by 8.");
				count++;
			}
		}
		System.out.println("There are " + count + " numbers.");
		System.out.println("Enter some text and I wil find the longest streak.");
		System.out.println(LongestStreak(scanner.nextLine()));
		scanner.close();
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