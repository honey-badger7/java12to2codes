package exception;

import java.util.Scanner;

public class Demo {
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter num1");
		int a=sc.nextInt();
		System.out.println("Enter num2");
		int b=sc.nextInt();
		
		try {
		System.out.println(a/b);
		}finally {
		System.out.println("finally");
		sc.close();
		}
		
		
		System.out.println("End");
	}

}
