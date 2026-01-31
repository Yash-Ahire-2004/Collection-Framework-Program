package collection.ArrayList;

import java.util.ArrayList;

public class ArrayListProgramAddMethods {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		System.out.println(al.isEmpty());
		System.out.println(al);
		al.add(10);
		al.add("Yash");
		al.add(true);
		al.add(null);
		al.add(10);
		System.out.println(al.isEmpty());
		System.out.println(al);
		System.out.println(al.size());

		System.out.println("**************************");

		ArrayList a1 = new ArrayList();
		a1.add("Kantara");
		a1.add("Bhaubali");
		a1.add("Coolie");
		System.out.println(a1);
		System.out.println("Size of a1: " + a1.size());

		System.out.println("**************************");

		ArrayList a2 = new ArrayList();
		a2.add("KGF2");
		a2.add("GGVV");
		System.out.println(a2);
		System.out.println("Size of a2: " + a2.size());
		a2.add(a1);
		System.out.println(a2);
		System.out.println("Size of a2: " + a2.size());

		System.out.println("**************************");

		ArrayList a3 = new ArrayList();
		a3.add(10);
		a3.add(20);
		a3.add(30);
		System.out.println(a3);
		System.out.println("Size of a3: " + a3.size());

		System.out.println("**************************");

		ArrayList a4 = new ArrayList();
		a4.add(40);
		a4.add(50);
		a4.addAll(a3);
		System.out.println(a4);
		System.out.println("Size of a4: " + a4.size());

		System.out.println("**************************");

		ArrayList a5 = new ArrayList();
		a5.add(true);
		a5.add(null);
		a5.add(null);
		a5.add(10);
		System.out.println(a5);
		a5.add(2, "RCB");
		System.out.println(a5);

		System.out.println("**************************");

		ArrayList a6 = new ArrayList();
		a6.add("Start");
		a6.add("Acclerate");
		a6.add("Boom!!");
		System.out.println(a6);
		a6.addAll(1, a5);
		System.out.println(a6);
	}
}