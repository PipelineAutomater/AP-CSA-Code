package how2createdefaultpackage;

import java.util.Scanner;

public class IsHappyNumber {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Is your number a happy number?");
		System.out.println(isHappyNumber(input.nextInt()));
		input.close();
	}
	public static boolean isHappyNumber(int num) {
		int squareSum = 0;
		while (num > 0) {
			squareSum += Math.pow(num%10, 2);
			num /= 10;
		}
		return (squareSum/10 == 0) ? (squareSum == 1) ? true:false : isHappyNumber(squareSum);
	}
}
