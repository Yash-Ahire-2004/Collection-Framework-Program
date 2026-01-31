package collection.Comparator;

public class Student {
	String name;
	int age;
	int rollNo;
	String course;

	@Override
	public String toString() {
		return "Student [name=" + name + "]";
	}

	public Student(String name, int age, int rollNo, String course) {
		super();
		this.name = name;
		this.age = age;
		this.rollNo = rollNo;
		this.course = course;
	}
}