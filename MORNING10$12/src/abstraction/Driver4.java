package abstraction;

import java.util.Scanner;

public class Driver4 {
	public static void main(String[] args) {
		
		System.out.println("Choose type of cab");
		Cab c;
		int choice=new Scanner(System.in).nextInt();
		if(choice==1) {
			c=new Mini();
		}
		else if(choice==2) {
			c=new Sedan();
		}4
		else if(choice==3) {
			c=new Suv();
		}else {
			System.out.println("sorry ");
			return;
		}
		
		c.book();
		
	}

}
