/**
 * 
 */

/**
 * 
 */
public class StringPractice {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "xy"; //reference types
		String s2 = s1; //s2 has the same address as s1.
		String s3 = "xy";
		boolean b1 = s1==s2; //This doesn't prove that there is a pool: the memory address is always copied when you do something like s2 = s1, no matter what 
		//the object is.
		boolean b2 = s1==s3; //This is what proves that there is a pool: normally, two different objects would have been created, and each of them should point 
		//to different objects, so this statement should be false, but because of the pool, it is true.
		System.out.println("b1 " + b1);
		System.out.println("b2 " + b2);
		String s4 = new String("xy");
		boolean b3 = s1==s4;
		System.out.println("b3 " + b3);
		String s5 = new String("xy");
		boolean b4 = s4==s5;
		System.out.println("b4 " + b4);
		s1="xyz"; //"xy" will not be destroyed because s2 is still pointing to it.
		b1 = s1==s2;
		System.out.println("b1 " + b1);
		String s8 = "Hello";
		String s9 = s8 + "world";
		String s10 = "Helloworld";
		boolean b5 = s9==s10; //Uses StringBuilder or StringBuffer and their append method to concatenate Strings, and for conversion, it uses toString. Since StringBuilder uses adhoc (as needed) memory, it uses the heap, which is why this statement returns false. Dynamic memory uses the heap. Memory management techniques depend on the OS, Java version, version configuration, etc.
		System.out.println("b5 " + b5);
		
		String s11 = "Welcome Class";
		String s12 = new String("Welcome Class");
		System.out.println("Reference Comparison " + (s11==s12));
		System.out.println("Value Comparison " + s11.equals(s12));
		int i = s12.indexOf("ss");
		System.out.println("index of SS " + i);
		int i2 = "cap".compareTo("cat");
		System.out.println(i2);
		i2 = "cap".compareTo("captain");
		System.out.println(i2);
		i2 = "c".compareTo("C");//This uses ASCII to compare them.
		System.out.println(i2);
		int len = s12.length();
		System.out.println(len);
		char c = s12.charAt(5);
		System.out.println(c);
		System.out.println(s12.substring(5));
		System.out.println(s12.substring(s12.indexOf('m')));
		System.out.println(s12.substring(3,8));
	}

}
