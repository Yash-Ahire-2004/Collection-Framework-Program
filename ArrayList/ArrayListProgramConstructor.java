package collection.ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class ArrayListProgramConstructor {
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		hs.add(10);
		hs.add(45);
		hs.add(35);
		hs.add(10);
		hs.add(7);
		System.out.println(hs);

		ArrayList al = new ArrayList(hs);
		System.out.println(al);
		Collections.sort(al);
		System.out.println(al);
	}
}