package p1;


public class Demo {
	static int a=1;
	public static void print() {
		if(a==11) return;
		System.out.println("hi");
		a++;
		print();
	
	}
	
	
	public static void main(String[] args) {
		print();
	}

}
