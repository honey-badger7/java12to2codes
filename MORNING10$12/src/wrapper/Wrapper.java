package wrapper;

public class Wrapper {
	
	public static void main(String[] args) {
		
		int p=30;
		Integer p1=Integer.valueOf(p);//boxing
		
		Integer a=10;//autoboxing
		
		Integer i=a;
		
		System.out.println(i*100);
		
		
		Character ch='a';
		
		Boolean b=true;
		
		
		
		
		
		int b2=a.intValue();//unboxing
		
		int b3=a;//autounboxing
		
		
		//parsing
		Integer a1=Integer.parseInt("5000");
		System.out.println(a1*2);
		
		boolean bl=Boolean.parseBoolean("True1");
		
		System.out.println(bl);
		
		Integer ii=null;
		int bb=ii;
		System.out.println(bb);
		
	}

}
