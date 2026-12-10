/**
 * 
 */

/**
 * 
 */
public class InsertionSort {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {10,120,-4,3,6,7,9,8};
		printArr(insertionSort(a));
	}
	
	public static int[] insertionSort(int[] a) {
		for (int i = 1; i < a.length; i++) {
			int otherI = i;
			for (int j = otherI-1; j >=0; j--) {
				if (a[otherI] < a[j]) {
					int temp = a[otherI];
					a[otherI] = a[j];
					a[j] = temp;
					otherI--;
				} else {
					break;
				}
			}
		}
		return a;
	}
	
	public static void printArr(int[] a) {
		for (int i : a) {
			System.out.print(i + " ,");
		}
		System.out.println();
	}

}
