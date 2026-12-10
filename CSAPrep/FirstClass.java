package CSAPrep;

public class FirstClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 this is a comment
		 this is a continuation
		 */
		System.out.print("Hello");
		System.out.println("World");
		System.out.println("out");
		String str = "public";
		String c = new String("why");
		double d = (double) (3/2);
		System.out.println("1" + 2 + 3 + 4 + "hello");
		c= c.toUpperCase();
		System.out.println (c);
		//primitive types (exam required)
		 int i = 1;
		 int j = i; //copies the value in i
		 double d23 = 1.2;
		 boolean b = true;
		 
		 //primitive types (not required)
		 float f = 1.2f; //How do you tell 1.2 is supposed to be a float and not a 
		 //double? using this float literal format with an f at the end
		 long l = 10L; //Again, this is a long and not an int: 10 would be an integer
		 //literal, putting the L at the end specifies its a long.
		 
		 //reference types
		 String s = "Hello World";
		 String ss = s;
		 final int y = 0;
		 FirstClass fc = new FirstClass();
		 System.out.println(fc);
		 
		 //operators
		 double h = 1.0/2;
		 
		 boolean b2; //variable declaration
		 b2 = false; //initialization
		 b2 = true; //changing
		 
		 boolean b3 = false;
		 
		 int u = 100;
		 u = u + 1; //same thing
		 u += 1; //same thing
		 u-= 1; // u = u -1;
		 u *= 1; // u = u *1;
		 u /= 3; //u = u/3;
		 u++;
		 u--;
		 ++u;
		 --u;
		 
		 int i2 = Integer.MAX_VALUE;
		 System.out.println(i2);
		 i2++;
		 System.out.println(i2);
		 int i3 = Integer.MIN_VALUE;
		 
		 //Escape Sequences
		 System.out.println("Roshan said these famous words: \nHello");
		 System.out.println("Hello".equals("Hello"));
		 System.out.println("1".compareTo("hello"));
	}

}