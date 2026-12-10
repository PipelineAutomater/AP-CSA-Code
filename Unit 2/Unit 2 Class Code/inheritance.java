package how2createdefaultpackage;

public class inheritance {
	public inheritance() {
		System.out.println("hello");
	}
	public void method() {
		System.out.println("stuff");
	}
	
	public static void main(String[] args) {
		Otherclass o = new Otherclass();
		o.method();
	}
}

class Otherclass extends inheritance {
	public Otherclass() {
		System.out.println("h");
		super();
	}
	public void method() {
		System.out.println("hello");
		super.method();
	}
}
