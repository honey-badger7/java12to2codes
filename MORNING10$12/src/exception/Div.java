package exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class Div {
	public static void div(int a,int b) throws ClassNotFoundException,FileNotFoundException{
		System.out.println(a/b);
	
		Class.forName(" ");
		
		File f=new File(" ");
		FileOutputStream fos=new FileOutputStream(f);
	}
	
	public static void load(String name) throws ClassNotFoundException{
		Class.forName(name);
	}
	
	public static void main(String[] args) throws ClassNotFoundException,FileNotFoundException{
		try {
		div(10, 0);
		}
		catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		
		load("Student");
		System.out.println("end");
	}

}
