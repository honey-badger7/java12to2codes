package comparable;

import java.util.Arrays;

public class StudentDriver {
	
	public static void main(String[] args) {
		
//		int[] arr= {3,7,1,2,34,7,90};
//		System.out.println(Arrays.toString(arr));
//		
//		Arrays.sort(arr);
//		
//		System.out.println(Arrays.toString(arr));
		
		Student s1=new Student(1, "Sheela", 21, 5.8f);
		Student s2=new Student(12, "Munni", 22, 6f);
		Student s3=new Student(23, "Shakila", 23, 5.9f);
		Student s4=new Student(16, "Shilpa", 22, 5.8f);
		Student s5=new Student(20, "Babita", 24, 6f);
		Student s6=new Student(3, "Shabnam", 20, 5.9f);
		
//		System.out.println(s2.compareTo(s1));
		
		Student[] students= {s1,s2,s3,s4,s5,s6};
		
		for(Student s:students) {
			System.out.println(s);
		}
		System.out.println("================================");
		Arrays.sort(students);
		
		for(Student s:students) {
			System.out.println(s);
		}
		
		
		
	}

}
