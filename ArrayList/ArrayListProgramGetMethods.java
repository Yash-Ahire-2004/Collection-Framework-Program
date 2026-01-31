package collection.ArrayList;

import java.util.ArrayList;

public class ArrayListProgramGetMethods {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add("Yash");
		al.add(10);
		al.add(10);
		al.add(true);
		al.add(null);
		System.out.println(al);
		System.out.println(al.get(0));
		System.out.println(al.get(3));

		for (int i = 0; i < al.size(); i++) {
			Object o = al.get(i);
			System.out.println(o);
		}
	}
}