package collection.TreeSet;

import java.util.TreeSet;

public class TreeSetProgram {
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<Integer>(new DescendingComparator());
		ts.add(65);
		ts.add(32);
		ts.add(-2);
		ts.add(78);
		ts.add(56);
		ts.add(84);
		System.out.println(ts);
		
		TreeSet<Integer> ts1 = new TreeSet<Integer>();
		ts1.add(65);
		ts1.add(32);
		ts1.add(-2);
		ts1.add(78);
		ts1.add(56);
		ts1.add(84);
		System.out.println(ts1);
	}
}