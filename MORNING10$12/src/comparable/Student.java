package comparable;

import java.util.Objects;

public class Student implements Comparable<Student>{
	
	int rollNo;
	String name;
	int age;
	float height;
	public Student(int rollNo, String name, int age, float height) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
		this.height = height;
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, height, name, rollNo);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Float.floatToIntBits(height) == Float.floatToIntBits(other.height)
				&& Objects.equals(name, other.name) && rollNo == other.rollNo;
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", age=" + age + ", height=" + height + "]";
	}
//	ascending
	@Override
	public int compareTo(Student s) {
		if(age>s.age) {
			return 1;
		}else if(age<s.age){
			return -1;
		}
		return 0;
		
	}
	
//	//ascending
//	@Override
//	public int compareTo(Object o) {
//		Student s=(Student)o;
//		return age-s.age;
//		
//	}
//	
	
	
	//descending
//	@Override
//	public int compareTo(Object o) {
//		Student s=(Student)o;
//		if(age>s.age) {
//			return -1;
//		}else if(age<s.age){
//			return 1;
//		}
//		return 0;
//		
//	}
	
	
//	//descending
//	@Override
//	public int compareTo(Object o) {
//		Student s=(Student)o;
//		return s.age-age;
//		
//	}
	
	



	
//	//comapare with name(descending)
//		@Override
//		public int compareTo(Object o) {
//			Student s=(Student)o;
//			
//			return s.name.compareTo(name);
//			
//		}
	
	

}
