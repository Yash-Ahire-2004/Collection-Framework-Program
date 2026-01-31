package collection.ArrayList;

import java.util.ArrayList;

public class ArrayListProgramIndexOfMethods {
	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		a1.add(20);
		a1.add(null);
		System.out.println(a1);
		System.out.println(a1.indexOf(30));
		System.out.println(a1.indexOf(20));
		System.out.println(a1.lastIndexOf(20));
		System.out.println(a1.lastIndexOf('p'));
	}
}