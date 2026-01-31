package collection.ArrayList;

import java.util.ArrayList;

public class ArrayListProgramToArrayMethods {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add("Triumph Speed 400");
		al.add("RE Hunter 350");
		al.add("RE GT 650");
		al.add("RE Himalayan 411");
		al.add("Hero Splendor +");

		Object[] arr = al.toArray();
		for (Object bike : arr) {
			System.out.println(bike);
		}
	}
}