/**
 * 
 */

/**
 * 
 */

import java.util.ArrayList;

public class ArrayListPractice {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add((int)(Math.random()*21));
		a.add(5);
		a.add(9);
		a.add(1,25);
		a.add(36);
		System.out.println(a.size());
		System.out.println(a);
		a.set(2, 6);
		
		ArrayList<Animal> zoo = new ArrayList<Animal>();
		
		zoo.add(new Animal("Elephant", "Babar"));
		zoo.add(new Animal("Monkey", "Boots"));
		zoo.add(new Animal("Monkey", "Goerge"));
		zoo.add(new Animal("Octopus", "Oswald"));
		zoo.add(new Animal("Pig", "Peppa"));
		zoo.add(new Animal("Bunny", "Max"));
		
		zoo.add(new Animal("Rat", "PK"));
		zoo.add(new Animal("Monkey", "PK"));
		zoo.add(new Animal("Ape", "PK"));
		zoo.add(new Animal("Baboon", "PK"));
		zoo.add(new Animal("Buffoon", "PK"));
		
		System.out.println(Animal.insertionSort(zoo));
	}
}

class Animal {
	private String type;
	private double weight;
	private String name;
	private int age;
	private boolean isAquatic;
	
	public Animal(String type, String name) {
		this.type = type;
		this.name = name;
		isAquatic = false;
	}
	
	public String toString() {
		return this.getName();
	}
	
	public String getName() {
		return name;
	}
	
	public static ArrayList<Animal> insertionSort(ArrayList<Animal> a) {
		if (a == null || a.size() == 0) {
			return null;
		}
		for (int i = 1; i < a.size(); i++) {
			for (int j = i; j > 0; j--) {
				if (a.get(j).toString().compareToIgnoreCase(a.get(j-1).toString()) < 0) {
					Animal temp = a.get(j-1);
					a.set(j, a.get(j-1));
					a.set(j-1, temp);
				} else {
					break;
				}
			}
		}
		return a;
	}
}