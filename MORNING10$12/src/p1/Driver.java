package p1;

public class Driver {
	
	public static void main(String[] args) {
		String s1="Sheela";//0x1
		String s2="Shakila";//0x2
		System.out.println(s1==s2);
		String s3="Sheela";//0x1
		System.out.println(s1==s3);//true
		
		
		String s4=new String("Sheela");//0x4
		System.out.println(s4==s1);//false
		
		System.out.println(s1);
		System.out.println(s4);
		
	}

}
