package collection.HashSet;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class HashSetProgram {
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		System.out.println(hs.add(10));
		System.out.println(hs.add(null));
		System.out.println(hs.add(67));
		System.out.println(hs.add(false));
		System.out.println(hs.add(10));
		System.out.println(hs);

		HashSet<Integer> hs1 = new HashSet<Integer>();
		hs1.add(-45);
		hs1.add(12);
		hs1.add(33);
		hs1.add(1);
		hs1.add(56);
		hs1.add(18);
		System.out.println(hs1);

		List<Integer> l = new ArrayList<Integer>(hs1);
		Collections.sort(l);
		System.out.println(l);
	}
}