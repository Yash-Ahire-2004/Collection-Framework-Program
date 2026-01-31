package collection.Vector;

import java.util.Vector;

public class VectorProgram {
	public static void main(String[] args) {
		Vector v1 = new Vector();
		v1.addElement(20);
		v1.addElement(45);
		v1.add(56);
		v1.add(67);
		System.out.println(v1);

		System.out.println("*********");

		Vector v2 = new Vector(4);
		v2.addElement(57);
		v2.add(85);
		v2.addElement("Kalki");
		v2.add(78);
		System.out.println(v2);
		System.out.println(v2.size());
		System.out.println(v2.capacity());
		v2.add(25);
		System.out.println(v2);
		System.out.println(v2.size());
		System.out.println(v2.capacity());

		System.out.println("*********");

		Vector v3 = new Vector(4, 2);
		v3.addElement(57);
		v3.add(85);
		v3.addElement("Kalki");
		v3.add(78);
		System.out.println(v3);
		System.out.println(v3.size());
		System.out.println(v3.capacity());
		v3.add(25);
		System.out.println(v3);
		System.out.println(v3.size());
		System.out.println(v3.capacity());
	}
}