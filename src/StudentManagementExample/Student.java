package StudentManagementExample;

import java.util.Objects;

public class Student implements Comparable<Student> {
	int id;
	String name;
	String cls;
	double grade;
	
	public Student(int id, String name, String cls, double grade) {
		// TODO Auto-generated constructor stub
		this.id = id;
		this.name = name;
		this.cls = cls;
		this.grade = grade;
	}

	@Override
	public int compareTo(Student s) {
		// TODO Auto-generated method stub
		return Double.compare(s.grade, this.grade);
	}
	
	@Override
	public boolean equals(Object o) {
		if(this == o) {
			return true;
		}
		if(!(o instanceof Student)) {
			return false;
		}
		Student s = (Student) o;
		return id == s.id;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	
	@Override
	public String toString() {
		return id + " " + name + " " + cls + " " + " " + grade;
	}

}
