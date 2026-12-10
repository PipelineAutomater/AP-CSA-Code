/**
 * 
 */

/**
 * 
 */
package how2createdefaultpackage;

import java.util.*;

public class ITS {

	/**
	 * @param args
	 */
	public static Car c;
	public static String e="";
	public static String n;
	public static void main(String[] args)
	{
		String s = "hello";
		int i= 40;
		int p=Integer.parseInt("60");
		System.out.println("Parsed int "+ p);
		String fs = String.format("Good morning %s!", s);
		System.out.println(fs);
		String str1 = String.format("%d", 2112); // Integer value
		//See the point
		System.out.println("The Year is "+ 2000+23);
		System.out.println(String.format("The Year is %d", 2000+23));
		
		String str2 = String.format("%f", 98.7); // Float value
	    String str3 = String.format("%x", 101);  // Hexadecimal value
	    String str4 = String.format("%o", 023);  // Octal value
	    String str5 = String.format("%tc", new Date()); // Date object
	    String str6 = String.format("%c", 'Z');  // Char value
	    String str7 =String.format("%b", "True"); //boolean value
	    
	    System.out.println(str1); // 2112
	    System.out.println(str2); // 98.700000
	    System.out.println(str3); // 65
	    System.out.println(str4); // 23
	    System.out.println(str5); // Thu Jan 05 20:52:06 GMT 2023
	    System.out.println(str6); // Z
	    System.out.println(str7);
		String fs2 = String.format("%d Good morning %d!", 47, 87);
		System.out.println(fs2);
		int i2 =5;
		do
		{
			System.out.println(i + " is negative ");
		}
		while (i<0);
		
		switch (i2)
		{
		case 1:
			System.out.println("i2 is" + i2);
		case 2:
			System.out.println("i2 is" + i2);
		case 3:
			System.out.println("i2 is" + i2);
		case 4:
			System.out.println("i2 is" + i2);
		case 51:
			System.out.println("i2 is" + i2);
		default:
			System.out.println("i2 is" + i2);
		}
		
		testArray(67);
		System.out.println("Very important code is here");
		testNull(e,c);
		testNull(n,c);
	}
	
	public static void testNull(String s, Car cl)
	{
		if (s==null)
		{
			System.out.println("s is null");
		}
		else if(s.isEmpty())
		{
			System.out.println("s is empty");
		}
		if (cl ==null)
		{
			System.out.println("car is null");
		}
	}
	
	public static void testArray(int age)
	{
		int[] iArr = {6,3,5,7,8};
		try
		{
			if (iArr[5] == 5)
			{
				System.out.println("Found it");
			}
			///this is xml documentation
		}
		catch(Exception e)
		{
			//catch(ArrayIndexOutOfBoundsException e) : you can catch specific type of exceptions
			System.out.println(e.getMessage());
			//throw(e);
			//this is where you can add code and also generate log
			//or throw the exception or send a user- friendly message
			///
			if(age <18)
			{
				System.out.println("too young, can't vote");
			}
		}
		finally
		{
			//close DB connection
			
			System.out.println("in the finally");
		}
	}

}

class Car
{
	String make;
	int year;
	public Car()
	{
		make="Lamb";
		year=2021;
	}
}
