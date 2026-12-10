/**
 * 
 */
package how2createdefaultpackage;

import java.util.Scanner;

/**
 * 
 */
public class PracticingForAWhile {

	/**
	 * @param args
	 */
	
	private static Scanner input = new Scanner(System.in);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Input a number and I will give its factorial.");
		System.out.println(Factorial(Integer.parseInt(input.nextLine())));
		System.out.println("How many Fibinocci Sequence terms?");
		Fib(Integer.parseInt(input.nextLine()));
		System.out.println("Give me a number and I will reverse it.");
		System.out.println(ReverseNum(Integer.parseInt(input.nextLine())));
		System.out.println("Play the largest score game.");
		System.out.println(LargestScore());
		input.close();
	}
	//num>=0
	public static int Factorial(int num) {
		return (num == 0) ? 1: num * Factorial(num - 1);
	}
	
	//count >= 2
	public static void Fib (int count) {
		int i = 2, term = 1, prevTerm = 1;
		System.out.print("1, 1, ");
		while (i < count) {
			term += prevTerm;
			prevTerm = term - prevTerm;
			System.out.print((i == count - 1) ? term + "\n":term + ", ");
			i++;
		}
	}
	
	//num >=0;
	public static int ReverseNum(int num) {
		int reversedNum = 0;
		while (num > 0) {
			reversedNum *= 10;
			reversedNum += num%10;
			num/=10;
		}
		return reversedNum;
	}
	
	public static int LargestScore() {
		int lrg = input.nextInt();
		int inNum = lrg;
		while (inNum != -1) {
			inNum = input.nextInt();
			if (inNum>lrg)
				lrg = inNum;
		}
		return lrg;
	}
}