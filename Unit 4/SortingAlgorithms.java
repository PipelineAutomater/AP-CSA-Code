/**
 * 
 */

/**
 * 
 */
public class SortingAlgorithms {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {24,12,3,60,12,15,72,18};
		insertionSort(a);
		printArr(a);
	}
	
	public static void printArr(int[] a) { //traversing array elements
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + ",");
		}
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
	
	public static void insertionSort(int[] a) { //since the argument is a reference type, no need for a return type (other than void) for this function.
		for (int i = 1; i < a.length; i++) {
			int increment = 0;
			for (int j = i - 1; j >= 0; j--) {
				if (a[i - increment] < a[j]) {
					int temp = a[i - increment];
					a[i - increment] = a[j];
					a[j] = temp;
					increment++;
				} else {
					break;
				}
			}
		}
	}
}
