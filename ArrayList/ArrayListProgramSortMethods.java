package collection.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListProgramSortMethods {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(35);
		al.add(10);
		al.add(12);
		al.add(46);
		al.add(18);
		System.out.println(al);
		Collections.sort(al);
		System.out.println("After Sorting: " + al);
		Collections.reverse(al);
		System.out.println("Descending Order: " + al);
	}
}