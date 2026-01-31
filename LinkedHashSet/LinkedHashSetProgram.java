package collection.LinkedHashSet;

import java.util.LinkedHashSet;

public class LinkedHashSetProgram {
	public static void main(String[] args) {
		LinkedHashSet lhs = new LinkedHashSet();
		lhs.add(null);
		lhs.add("King");
		lhs.add(8);
		lhs.add(11.01);
		lhs.add("Black");
		lhs.add("max");
		System.out.println(lhs);
	}
}