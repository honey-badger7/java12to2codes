package exception;

import java.util.Scanner;

public class Example {
	
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter num1");
		int a=sc.nextInt();
		System.out.println("Enter num2");
		int b=sc.nextInt();
		int[] arr= {1,2,3,4,5,6};
		
		try {
			try {
			Class.forName("Student");
			}catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			System.out.println(a/b);
			System.out.println(arr[10]);
			
		}
		catch(ArithmeticException | ArrayIndexOutOfBoundsException  e) {
			System.out.println(e.getMessage());
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		System.out.println("Main end");
		}

}
