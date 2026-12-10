/**
 * 
 */

/**
 * 
 */

import java.util.Scanner;

public class AgeCalculation {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int currentYear = 2025;
//		int currentMonth = 8;
//		Scanner obj = new Scanner (System.in);
//		System.out.println("Enter the year that you were born.");
//		int birthYear = obj.nextInt();
//		System.out.println("Enter the month that you were born.");
//		obj.nextLine();
//		int birthMonth = obj.nextInt();
//		if (birthMonth > currentMonth) {
//			System.out.println("You are " + (currentYear - 1 - birthYear) + " years and " + currentMonth + " months old.");
//		} else {
//			System.out.println("You are " + (currentYear - birthYear) + " years and " + (currentMonth - birthMonth) + " months old.");
//		}
//		obj.close();
		
		int currentYear = 2025;
		int currentMonth = 9;
		
		int birthYear = 1111;
		int birthMonth = 12;
		
		int ageInYears = currentYear - birthYear;
		int ageInMonths = currentMonth - birthMonth;
		
		if (ageInMonths < 0) {
			ageInYears--;
			ageInMonths += 12;
		}
		
		System.out.println("Your age is " + ageInYears + " years and " + ageInMonths + " months.");
		
	}
	/*
	 * Ms. Tamboli's code
	 * years = currentYear - birthYear
	 * months = month - birthMonth
	 * if (months < 0)
	 * year--;
	 * month = (abs)month; //This doesn't work. Instead, do
	 * month = 12-(abs)month;
	 */
}
