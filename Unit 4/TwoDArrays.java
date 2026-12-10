public class TwoDArrays {
	public static void main(String[] args) {
		int[] nums = new int[10];
		int[][] table1 = new int[5][5];
		int[][] table2 = new int[4][]; //we don't know the number of columns
		String[][]table3={{"A", "B", "C"},{"G", "H", "I"}}; //each {} represents a row; A is at 0,0; H is at 1,1; I is at 1,2;
		//the line above shows how 2D arrays are just arrays of arrays, where each element is a one dimensional array representing each row
		table2[0] = new int[6]; //the 0th row is a new int[] of 6 columns
		table2[1] = new int[4];//different number of columns in each row: irregular arrays
		table2[2] = new int[5];
		table2[3] = new int[2];
		//fill in table 2
		for (int i = 0; i < table2.length;i++) { //will always need two for loops: one to go through each row and one to go through each column
			for (int j = 0; j < table2[i].length; j++) { //table2[i].length gives the number of columns in that row
				table2[i][j]=i*j;
			}
		}
		/*
		 * prints out:
		 *  0 1 2 3 4 
			1 2 3 4 5 
			2 3 4 5 6 
			3 4 5 6 7 
			4 5 6 7 8 
		 */
		for (int i = 0; i < table1.length;i++) { 
			for (int j = 0; j < table1.length; j++) { //no need to put [i] because the row and column numbers are the same, but putting [i] will always work
				table1[i][j] = i+j;
			}
		}
		printTable(table1);
		System.out.println();
		printTable(table2);
	}
	
	public static void printTable(int[][] table2) {
		for (int i = 0; i < table2.length;i++) {
			for (int j = 0; j < table2[i].length; j++) {
				System.out.print(table2[i][j] + " ");//print, not println, prints it as a table
			}
			System.out.println();
		}
	}
	
	
	public static boolean isKeyFound(int[][] table2, int key) {
		for (int i = 0; i < table2.length;i++) {
			for (int j = 0; j < table2[i].length; j++) {
				if (table2[i][j] == key) {
					System.out.println("Found in row " + (i + 1) + " and column " + (j + 1));
					return true;
				}
			}
		}
		return false;
	}
}