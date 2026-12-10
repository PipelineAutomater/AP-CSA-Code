/**
 * 
 */

/**
 * 
 */
import java.io.*;
import java.util.Scanner;

public class FilesPractice {

	/**
	 * @param args
	 */
	public static void main(String[] args) //throws IOException 
	{
		// TODO Auto-generated method stub
		int[] a = {1,2,3,4,5,6,7,8,9,10};
		addEveryOtherNumber(a);
		
		String[] words = readWordle();
		
		File f = new File("C:\\Users\\s414701\\Documents\\data.txt");
		Scanner s = null; //Have to declare it here so that it is not local to the try and can't be closed from finally.
		//Has to be null, or else s.close() in the finally block will throw an error saying it might not have been initialized.
		try { 
			int cnt = 0;
			s = new Scanner(f);
			while(s.hasNext()) {
				System.out.println(s.nextInt());
				cnt++;
			}
			System.out.println("Number of students: " + cnt);			
		} catch(Exception e) {
			System.out.println(e.toString());
		}
		finally {
			if (s != null) { //If it threw an exception when trying to assign an Scanner object in the try statement, 
				//it'll remain null. You can't call the close method on a null object, so we need this conditional.
				s.close();
			}
		}
	}
	
	public static void addEveryOtherNumber(int[] a) {
		int sum = 0;
		for (int i = 0; i < a.length; i+=2) {
			sum+=a[i];
		}
		System.out.println(sum);
	}
	
	public static String[] readWordle() //throws IOException     this is needed if you want to throw an IOException from the code, but throws Exception is not needed for generic exceptions. If you include this line, you can't call the function from main without handling the exception that this function might throw.
	{
		File f = new File("C:\\Users\\s414701\\Documents\\Wordle.txt");
		try {
			Scanner s = new Scanner(f); //You can have multiple Scanner objects open at the same time as long as you have the 
			//buffer/RAM for it. It is good practice to close them before opening a new one if you are only using them sequentially though. 
			//You could also create different processing threads.
			String[] words = new String[25]; //ArrayLists would be handy here because we don't know how many words are in the Wordle.txt file
			//Tradeoff in programming: you don't want to go through a massive file just to count how many lines there are just to create an 
			//array of the correct size.
			int i = 0;
			while (s.hasNextLine()) {
				words[i++] = s.nextLine();
			}
			s.close();
			return words;
		} catch(IOException e) {
			//throw e; Can't have this or else it won't return null in the next line because the code stops working.
			return null;
		} catch (Exception e) {
			//throw e; //throw works with or without a ()
			return null; //All code paths must return something.
		}
	}

}
