/**
 * 
 */

/**
 * 
 */
public class ArraysPractice {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {6, 89, 63, 45, 12, 18, 3}; //this method assigns values and determines array size
		int[] i = new int[10]; //int array of 10 elements
		i[4] = 32; //no add or remove functions: just have to change the value at a specific spot
		String[] s = {"Java", "is", "cool"};
		System.out.println(a.length); //length is a property, not a function; it is an exposed attribute
		System.out.println("Hello World".length()); //for Strings, it has been implemented in Java as a function
		//iA.length = 1; You can't do this because length is declared with the final keyword
		//indices are same as String: for example, third index means fourth position: iA[3]
		System.out.println(a[3]);
		System.out.println(a); //Example output: [I@27716f4; this is the hex address for the memory address, because it is a reference type
		System.out.println(a.toString()); //Still gives the memory address
		printArr(a);
		System.out.println();
		System.out.println(findMin(a));
		printArr(i); //outputs 0,0,0,0,32,0,0,0,0,0,
		System.out.println();
		modifyArr(a, 3); //printing from the function adds 3 to each element in a and prints correctly.
		System.out.println();
		printArr(a); //When I print it using printArr(), it still prints out the original array.
		System.out.println();
		modifyArr2(a , 3);
		printArr(a);
		System.out.println();
		int[] dupsList = {18, 18, 18, 19, 20, 21, 23, 43, 21, 20, 33, 19};
		printArr(findDups(dupsList));
		System.out.println();
		printArr(reverse(dupsList));
		System.out.println();
		printArr(reverse2(dupsList));
		System.out.println();
		int[] dups = {18, 20, 22, 29, 31, 24, 28, 11, 12, 13};
		selectionSort(dups);
		printArr(dups);
		System.out.println();
	}

	public static void printArr(int[] a) { //traversing array elements
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + ",");
		}
	}
	
	public static int findMin (int[] a) {
		int min = a[0];
		for (int i = 1; i < a.length; i++) {
			if (a[i] < min)
				min = a[i]; //is it more efficient to store a[i] in a variable? Not in this case, because creating a variable each time just for an occasional execution of this line of code would make it less efficient. If you were making several comparisons, then it would be more efficient to store it in a variable.
		}
		return min;
	}
	
	public static String longestStr(String[] a) {
		String lrgst = a[0];
		for (int i = 1; i < a.length; i++) {
			if (a[i].length() < lrgst.length())
				lrgst = a[i];
		}
		return lrgst;
	}
	
	public static boolean contains(String[] a, String s) {
		for (int i = 0; i < a.length; i++) {
			if (a[i].equals(s)) {
				return true;
			}
		}
		return false;
	}
	
	public static void modifyArr(int[] a, int x) {
		for (int i:a) { //for-each loop: for each int element i in array a; i represents an element
			//the variable i stores a copy of the value from the array a. This is why the original array does not have these changes reflected.
			i = i + x; //this for each loop is limiting because it doesn't push the change back to the array because you don't have the index.
			System.out.print(i + ",");//In programming languages, you can pass in reference types by passing in the memory address to the function, and any changes to the object will be reflected everywhere.
		}
	}
	
	public static void modifyArr2(int[] a, int x) {
		for (int i = 0; i < a.length; i++) {
			a[i] += x; //when passing in an array, you're passing in the memory address of where it is saved, so the changes are reflected in the original array.
		}
	}
	
	public static int[] findDups(int[] a) { //can do this with one or two for loops
		int[] dups = new int[5]; //precondition: no more than 5 dups
		int ix = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) { //Before adding a[i] to dups[ix++], you can check if a[i] already exists in dups, nesting another loop within, because otherwise, if the argument is {3,3,3}, it'll but 3 into dups twice.
					dups[ix++] = a[i]; //or a[j]
					break; //Otherwise, if the list is 18,18,18, it'll put 18 twice on the first iteration of the outer loop because it compares the first 18 to the two other 18s.
				}
			}
		}
		return dups;
	}
	
	public static int[] reverse(int[] a) {
		int[] i = new int[a.length];
		for (int j = a.length-1; j >= 0; j--) {
			i[a.length-j-1] = a[j]; //You could also have a separate counter going from 0 to length - 1, but the len-j-1 thing does the same thing
		}
		return i;
	}
	
	public static int[] reverse2(int[] a) { //More efficient
		for (int i = 0; i < a.length/2; i++) { //Only halfway or else you're undoing what you just did
			int thing = a.length-1-i;
			int temp = a[thing];
			a[thing] = a[i];
			a[i] = temp;
		}
		return a;
	}
	
	public static int findMinIndex (int[] a, int start) {
		int min = a[start];
		int index = -1;
		for (int i = start + 1; i < a.length; i++) {
			if (a[i] < min)
				index = i;
				min = a[i]; //is it more efficient to store a[i] in a variable? Not in this case, because creating a variable each time just for an occasional execution of this line of code would make it less efficient. If you were making several comparisons, then it would be more efficient to store it in a variable.
		}
		return index;
	}
	
	public static void selectionSort(int[] a) {
		for (int i = 0; i < a.length-1; i++) {
			int temp = a[i];
			int minIndex = findMinIndex(a, i);
			a[i] = a[minIndex];
			a[minIndex] = temp;
		}
	}
}