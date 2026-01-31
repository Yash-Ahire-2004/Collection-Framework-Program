package collection.ArrayList;

import java.util.ArrayList;

public class ArrayListProgramContainsMethods {
	public static void main(String[] args) {
		System.out.println("contains() Method");
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		System.out.println(a1);
		System.out.println(a1.contains(10));
		System.out.println(a1.contains(null));
		
		System.out.println("**************************");

		System.out.println("containsAll() Method");
		ArrayList a2 = new ArrayList();
		a2.add(10);
		a2.add(20);
		a2.add(30);
		a2.add(40);
		System.out.println(a2);
		
		ArrayList a3 = new ArrayList();
		a3.add(null);
		a3.add(20);
		System.out.println(a2.containsAll(a3));
		
		ArrayList a4 = new ArrayList();
		a4.add(30);
		a4.add(10);
		System.out.println(a2.containsAll(a4));
	}
}