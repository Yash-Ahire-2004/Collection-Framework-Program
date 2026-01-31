package collection.LinkedList;

import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListProgram {
	public static void main(String[] args) {
		LinkedList li = new LinkedList();
		li.add(10);
		li.add(true);
		li.add(56);
		System.out.println(li);
		li.add(0, 18);
		System.out.println(li);
		li.addFirst("Virat");
		li.addLast("7");
		System.out.println(li);
		li.removeFirst();
		li.removeLast();
		System.out.println(li);
		System.out.println(li.get(2));
		System.out.println(li.get(0));
		System.out.println(li.getFirst());
		System.out.println(li.getLast());

		ArrayList al = new ArrayList();
		al.add(10);
		al.add(true);
		al.add(56);
		al.add(18);
		System.out.println(al);

		LinkedList li1 = new LinkedList(al);
		System.out.println(li1);
		li1.add(1, "Virat");
		li1.add(4, 7);
		System.out.println(li1);
		li1.remove(true);
		System.out.println(li1);
	}
}