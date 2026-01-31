package collection.ArrayList;

import java.util.ArrayList;

public class ArrayListProgramSetMethods {
	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		System.out.println(a1);
		a1.set(1, 100);
		System.out.println(a1);
	}
}