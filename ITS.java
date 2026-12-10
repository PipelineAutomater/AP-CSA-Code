
public class ITS {
	public static void main(String[]args) {
		System.out.println(-14%5);
		System.out.println("hello\rhi");
        System.out.println();
        System.out.println("hello " + 5*3 + " world");
        hello(null);
	}
	public static void hello(String[] args) {
		System.out.println(args[0]);
	}
}