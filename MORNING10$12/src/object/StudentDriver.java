package object;

import abstraction.Mini;

public class StudentDriver {
	
	public static void main(String[] args) {
		Student s1=new Student(1, "Sheela", 23);
		Student s2=new Student(2, "Shakila", 23);
		Student s3=new Student(1, "Sheela", 23);
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s3.hashCode());
		
		System.out.println(s1);
		
//		System.out.println(s1==s3);//false
		
		System.out.println(s1.equals(s3));
		
//		
		Mini m=new Mini();
		System.out.println(s1.equals(null));
		
	}

}
