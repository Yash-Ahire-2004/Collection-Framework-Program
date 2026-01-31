package collection.HashSet;

import java.util.Objects;

public class Student {
	String name;
	int age;
	int rollNo;
	String course;

	public Student(String name, int age, int rollNo, String course) {
		super();
		this.name = name;
		this.age = age;
		this.rollNo = rollNo;
		this.course = course;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + "]";
	}

	@Override
	public int hashCode() {
		return rollNo + 2450;
	}

	@Override
	public boolean equals(Object obj) {
		Student s = (Student) obj;
		return this.rollNo == s.rollNo;
	}
}