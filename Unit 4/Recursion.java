/**
 * 
 */

/**
 * 
 */

import java.util.Scanner;

public class Recursion {
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner (System.in);
		System.out.println("Enter an int");
		int num = s.nextInt();
		System.out.println(factorial(num));
		System.out.println(factorialRecursive(num));
	}
	
	public static int factorial(int n) {
		if (n==0) return 1;
		int product = 1;
		for (int i = 2; i <= n; i++) product *= i;
		return product;
	}
	
	public static int factorialRecursive(int n) {
		return (n==0) ? 1 : n*factorialRecursive(n-1);
	}
}