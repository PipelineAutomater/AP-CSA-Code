/**
 * 
 */

/**
 * 
 */
public class GiraffeFactory {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("");
		Giraffe g0;
		Giraffe g1 = new Giraffe();
		Giraffe g2 = new Giraffe("Red");
		System.out.println(g1.color);
		g1.color = "Brown"; //We can just the change the value of the attribute easily if we want since it is public.
		g1.eat();
		System.out.println(g1.color);
		System.out.println(g2.color);
		g2.eat();
		System.out.println(g1.getHeight());
		g1.setHeight(24);
		System.out.println(g1.getHeight());
	}
}
