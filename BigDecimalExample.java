/**
 * 
 */

/**
 * 
 */

import java.math.*;

public class BigDecimalExample {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double d = 1.1 * 1.6;
		System.out.println(d);
		double d1 = 1.1;
		double d2 = 1.6;
		if (d1*d2==1.76 ) {
			System.out.println("Multiplication works.");
		} else {
			System.out.println("How is this possible?");
		}
		float f = 1.1f * 1.6f;
		System.out.println(f);
		BigDecimal bd1 = new BigDecimal("1.1");
		BigDecimal bd2 = new BigDecimal("1.6");
		BigDecimal bdm = bd1.multiply(bd2);
		System.out.println(bdm);
	}

}
