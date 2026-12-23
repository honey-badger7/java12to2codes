package wrapper;

import object.Student;

public class Driver {
	
	public static void main(String[] args) {
		Box<Integer> b1=new Box<Integer>(10);
		
		Box b2=new Box("Sheela");
		
		Box<Student> b3=new Box<Student>(new Student(1, "Sheela", 10));
		

		
		System.out.println(b3.getData().name);//no need of downcasting
		
//		Integer i=(Integer)b3.getData();//CTE//type safety...
		
	}

}
