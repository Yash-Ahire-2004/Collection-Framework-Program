package collection.Comparable;

import java.util.ArrayList;
import java.util.Collections;

public class EmployeeDriver {
	public static void main(String[] args) {
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee("ABC", 45, 94567));
		al.add(new Employee("LMN", 18, 45678));
		al.add(new Employee("XYZ", 35, 56789));
		al.add(new Employee("PQR", 34, 67890));

		System.out.println("Before Sorting: ");
		System.out.println(al);
		Collections.sort(al);
		System.out.println("After Sorting: ");
		System.out.println(al);
	}
}