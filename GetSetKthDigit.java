/**
 * 
 */

/**
 * 
 */
public class GetSetKthDigit {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(getKthDigit(12345678, 2));
		System.out.println(setKthDigit(12345678, 2, 3));
	}
	
	public static int getKthDigit(int n, int k) {
		return (int) (n/Math.pow(10, k)%10);
	}
	
	public static int setKthDigit(int n, int k, int d) {
		return n - (getKthDigit(n,k) * (int)Math.pow(10, k)) + d * (int)Math.pow(10, k);
	}
}
