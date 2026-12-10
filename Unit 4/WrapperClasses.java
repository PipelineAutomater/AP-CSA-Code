/**
 * 
 */

/**
 * 
 */
public class WrapperClasses {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte by = 127; //Byte.MAX_VALUE
		int iMax = Integer.MAX_VALUE;
		int iMin = Integer.MIN_VALUE;
		System.out.println(iMax);
		System.out.println(iMin);
		System.out.println(++iMax);
		System.out.println(by);
		System.out.println(Byte.MIN_VALUE);
		int i = 5/3;
		System.out.println(i);
		double d = 5/3; //1.0
		double t = 5.0/3;
		int x=5;
		System.out.println(x);
		System.out.println(x+=1);
		System.out.println(x=+1);
		int y = x++;
		int z = ++x;
		System.out.println(x);
		System.out.println(y);
		System.out.println(z);
		System.out.println(t);
		Integer n1 = 9;
		Integer n2 = new Integer(5); //deprecated
		System.out.println(n1.compareTo(n2));
		System.out.println(Integer.toBinaryString(Integer.MAX_VALUE));
	}

}
