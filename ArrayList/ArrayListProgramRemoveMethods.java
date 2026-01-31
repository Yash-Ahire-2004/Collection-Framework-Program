package collection.ArrayList;

import java.util.ArrayList;

public class ArrayListProgramRemoveMethods {
	public static void main(String[] args) {
		
		System.out.println("remove() Method");
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(35);
		al.add("GGVV");
		al.add(true);
		al.add(null);
		System.out.println(al);
		System.out.println(al.size());
		al.remove("GGVV");
		System.out.println(al);
		System.out.println(al.size());
		al.remove(3);
		System.out.println(al);
		System.out.println(al.size());
		al.remove(1);
		System.out.println(al);
		System.out.println(al.size());
		al.remove(new Integer(10));
		System.out.println(al);
		System.out.println(al.size());

		System.out.println("**************************");
		
		System.out.println("removeAll() Method");
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);

		ArrayList a2 = new ArrayList();
		a2.add(100);
		a2.add(200);
		a2.add(10);
		a2.add(30);
		a2.add(20);

		System.out.println(a1);
		System.out.println(a2);
		a2.removeAll(a1);
		System.out.println(a1);
		System.out.println(a2);

		System.out.println("**************************");
		
		System.out.println("retainAll() Method");
		ArrayList a3 = new ArrayList();
		a3.add(10);
		a3.add(20);
		a3.add(30);
		a3.add(40);

		ArrayList a4 = new ArrayList();
		a4.add(100);
		a4.add(200);
		a4.add(10);
		a4.add(30);
		a4.add(20);

		System.out.println(a3);
		System.out.println(a4);
		a4.retainAll(a3);
		System.out.println(a3);
		System.out.println(a4);
		
		System.out.println("**************************");
		
		System.out.println("clear() Method");
		
		ArrayList a5 = new ArrayList();
		a5.add(10);
		a5.add(20);
		a5.add(30);
		System.out.println(a5);
		a5.clear();
		System.out.println(a5);
	}
}