package object;

import java.util.Objects;

public class Student {	
	int rollNo;
	public String name;
	int age;
	public Student(int rollNo, String name, int age) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, name, rollNo);
	}

	
	
	
	
	
	
	

}
