package how2createdefaultpackage;

public class Pizza {
	private static boolean stuffCrust;
	private int size;
	private double price;
	private String typeOfCheese;
	private boolean yummy;
	private boolean isStuffed;
	static int i;
	private String typeSauce;
	public String name;
	private static int count;
	
	public Pizza (boolean stuffCrust, boolean isStuffed) {
		Pizza.stuffCrust = stuffCrust;
		stuffCrust = Pizza.stuffCrust;
		this.isStuffed = isStuffed;
		isStuffed = this.isStuffed;
	}
	
	public Pizza (boolean s) {
		stuffCrust = s;
		System.out.println(stuffCrust);
		//System.out.println(Pizza.stuffCrust);
	}
	
	public Pizza () {
		size = 10;
		typeSauce = "marianara";
		price = 12.50;
		typeOfCheese = "American";
	}
	
	public Pizza (int sz, String sauce, boolean isS) {
		size = sz;
		typeSauce = sauce;
		isStuffed = isS;
	}
	
	public static int getCount() {
		return Pizza.count;
	}
	
	public static double getCount(int i) {
		 return i;
	}
	
	public String toString() {
		String ret = this.typeSauce + " " + size + " " + this.typeOfCheese;
		return ret;
	}
	
	public boolean equals(Pizza p) {
		if (this.getSize()==p.getSize()) {
			return true;
		}
		return false;
	}
	
	public boolean bake() {
		if (!yummy) {
			size+=2;
			price += 0.5;
			isStuffed = true;
		}
		return yummy = true;
	}
	
	public void setCheese(String typeOfCheese) {
		this.typeOfCheese = typeOfCheese;
	}
	
	public String getCheese() {
		return typeOfCheese;
	}
	
	public int getSize() {
		return size;
	}
	
	public void setSize(int size) {
		this.size = (size <= 10 && size > 0) ? size : this.size; 
	}
	
	public Pizza compareTo(Pizza p) {
		if (this.size > p.size) {
			return this;
		}
		return p;
		
	}
	
	public static void main(String[] args) {
		System.out.println(Pizza.i);
		Pizza obj = new Pizza(true);
		Pizza obj2 = new Pizza(true);
		obj.name = "Pizza";
		obj2.name = "Pizza2";
		obj.compareTo(obj2);
		System.out.println(obj.stuffCrust); //Works correctly
		obj.setSize(100);
		System.out.println(obj.getSize());
		System.out.println(obj.toString());
		System.out.println(Pizza.getCount(9));
		System.out.println(Pizza.getCount());
	}
}