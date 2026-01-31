package collection.HashSet;

import java.util.HashSet;

public class StudentDriver {
	public static void main(String[] args) {
		HashSet<Student> hs = new HashSet<Student>();
		hs.add(new Student("ABC", 21, 21, "Development"));
		hs.add(new Student("XYZ", 24, 15, "Testing"));
		hs.add(new Student("PQR", 21, 23, "Accounts"));
		hs.add(new Student("LMN", 20, 24, "HR"));
		System.out.println(hs);
	}
}