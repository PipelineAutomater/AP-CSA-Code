/**
 * 
 */

/**
 * 
 */
import java.util.Scanner;

public class FirstClass {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Minimum and maximum values of int.
		int i = 10; //32 bit integer
		int iMax = Integer.MAX_VALUE;
		int iMin = Integer.MIN_VALUE;
		System.out.println(iMax);
		System.out.println(iMin);
		
		//Overflow
		iMax = iMax + 1;
		System.out.println(iMax);
		
		//Byte
		System.out.println(Byte.MAX_VALUE);
		
		//Syntax for data types.
		float k = 10;
		float kk = 10.5f;
		double d = 12.5;
		
		//+ in concatenation and math.
		System.out.println("Welcome");
		System.out.print ("Hello CSA - P4");
		System.out.println("Help " + i);
		System.out.println(i+5+"help");
		System.out.println("help"+i+5);
		System.out.println("help"+(i+5));
		
		//Scanner
		Scanner input = new Scanner(System.in);
		System.out.println("What is your name?");
		String sName = input.nextLine(); //When this line executes, the cursor will wait for input in the console.
		System.out.println("Welcome " + sName);
		
		int bDate = input.nextInt();
		System.out.println("Happy Birthday on " + bDate);
		
		//Math
		System.out.println(5/2);
		System.out.println(5.0/2);
		System.out.println(5/2.0);
		System.out.println((double)5/2);
		System.out.println((double)(5/2));
		
		//Increments
		int x = 5;
		System.out.println("x = " + x);
		
		int y = x + 1;
		System.out.println("y = " + x); //6
		y=x++; //x=x+1;
		System.out.println("y = " + y);
		System.out.println("x = " + x);
		
		int z = ++x;
		System.out.println("z = " + z);
		System.out.println("x = " + x + "\n");
		
		//Decrement
		int a = 5;
		System.out.println("a = " + a);
		
		int b = a - 1;
		System.out.println("b = " + b);
		b=a--;
		System.out.println("b = " + b);
		System.out.println("a = " + a);
		
		int c = --a;
		System.out.println("c = " + c);
		System.out.println("a = " + a);
		
		//Comments
		//Single line comment
		/* Multiline comment
		 */
		///XML documentation
		/** Java documentation (JavaDoc)
		 */

		int s = sum(3,4);
		System.out.println(s);
		TestMathPkg();
		input.close();
	}
	
	public static int sum(int m, int n) //method signature
	{
		int s = m+n;
		return s;
	}
	
	public static void TestMathPkg() {
		System.out.println(Math.abs(-9));
		System.out.println(Math.abs(33.3));
		System.out.println(Math.pow(2, 6));
		System.out.println(Math.sqrt(625));
		System.out.println(Math.sqrt(6 + 3));
		System.out.println((int)Math.pow(2, 8));
		double rN = Math.random();
		System.out.println(rN);
		int iRN = (int)Math.random();
		System.out.println(iRN);
		System.out.println((int)Math.random()*10+1);
		System.out.println((int)Math.random()*(10-5) + 5);
		
		double r = Math.random();
		System.out.println(r);
		r = Math.random()*10;
		System.out.println(r);
		
		int i = (int) (Math.random() * 10);//0-10
		System.out.println(i);
		
		//5-10
		i = 5+(int)(Math.random()*5);
		System.out.println(i);
		
		//0-20
		int j = (int)Math.random()*20;
		System.out.println(j);
		
		//5-15
		i = 5+(int)(Math.random()*(15-5));
		System.out.println(i);
	}
}