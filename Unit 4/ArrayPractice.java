
public class ArrayPractice {
	public static void main(String[] args) {
		int[] a = new int[20];
		int count = 0;
		for (int i = 0; i < a.length; i++) {
			a[i] = (int)(Math.random()*41 + 5);
			if (a[i]%5==0)
				count++;
		}
		System.out.println(count);
	}
}
