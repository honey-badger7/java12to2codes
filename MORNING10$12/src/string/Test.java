package string;

public class Test {
	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer();//0x1
		System.out.println(sb.length());
		System.out.println(sb.capacity());
		System.out.println(sb);//0x1
		
		sb.append("Hii");
		
		System.out.println(sb);//0x1
		
		sb.append(" ANd Hello");
		
		System.out.println(sb);
		
		
		String s1="HI";//0x2
		String s2=s1+"Hello";//0x3
		System.out.println("s1: "+s1);//hi
		System.out.println("s2: "+s2);
		System.out.println("sb: "+sb);//Hii and Hello
		System.out.println("=====================");
	sb.append(" Bye");//ox1
		System.out.println("sb: "+sb);
		
		
		sb.reverse();
		
		System.out.println(sb);
		
		
		
//		StringBuilder sbb=new StringBuilder();
//		System.out.println(sbb.capacity());
//		sbb.append("1234567890123456");
//		System.out.println(sbb.capacity());
//		sbb.append("1");
//		System.out.println(sbb.capacity());
//		sbb.append("123456789012121212");
//		System.out.println(sbb.capacity());
//		System.out.println(sbb);
		
		
		StringBuffer sbb1=new StringBuffer("Sheela");
		System.out.println(sbb1.capacity());
		
		
		String s=new String(sbb1);
		
		
		
		
	}

}
