package collection.Comparator;

import java.util.ArrayList;
import java.util.Collections;

public class StudentDriver {
	public static void main(String[] args) {
		ArrayList<Student> al = new ArrayList<Student>();
		al.add(new Student("ABC", 23, 38, "Development"));
		al.add(new Student("XYZ", 22, 35, "Testing"));
		al.add(new Student("PQR", 21, 1, "Development"));
		al.add(new Student("IJK", 26, 39, "Testing"));
		al.add(new Student("LMN", 19, 25, "Development"));
		System.out.println(al);
		Collections.sort(al, new AgeComparator());
		System.out.println("After Sorting based on Age: " + al);
		Collections.sort(al, new NameComparator());
		System.out.println("After Sorting based on Age: " + al);
	}
}