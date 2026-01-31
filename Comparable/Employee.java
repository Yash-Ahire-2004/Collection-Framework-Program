package collection.Comparable;

public class Employee implements Comparable {
	String name;
	int empid;
	double salary;

	@Override
	public String toString() {
		return "Employee [name=" + name + ", empid=" + empid + ", salary=" + salary + "]";
	}

	public Employee(String name, int empid, double salary) {
		super();
		this.name = name;
		this.empid = empid;
		this.salary = salary;
	}

	@Override
	public int compareTo(Object o) {
		Employee e = (Employee) o;
		if (this.salary > e.salary)
			return +1;
		else if (this.salary == e.salary)
			return 0;
		else
			return -1;
	}
}