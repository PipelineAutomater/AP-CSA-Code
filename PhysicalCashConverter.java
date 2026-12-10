/**
 * 
 */

/**
 * 
 */
public class PhysicalCashConverter {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double money = 12.48;
		System.out.print("The number of physical cash in $" + money + " is ");
		int dollars = (int) money;
		System.out.print(dollars + " dollars");
		double leftover = money - dollars;
		money*=100;
		int quarters = (int)(money/25);
		System.out.println(quarters + " quarters");
		money -= quarters;
		int dimes = (int)(money/10);
		System.out.println(dimes + " dimes");
		money -= dimes;
		int nickels = (int)(money/5);
		System.out.println(nickels + " nickels");
		money-=nickels;
		System.out.println((int)money + " pennies");
	}

}
