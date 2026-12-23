package string;

import java.util.Arrays;

public class Demo {
	
	public static void main(String[] args) {
		String s1="        Sheela    bas  meri   hai bass  ";
		
		s1=s1.trim();
		
		s1=s1.replaceAll("\\s+", " ");
		System.out.println(s1);
		String[] arr=s1.split(" ");
		
		
		
		System.out.println(Arrays.toString(arr));
		for(String s:arr) {
			System.out.println(s);
		}
		
		
		String ss="pnEu6!mo6Nou@3ltra$MiCro$2sc9op&Ic8silIc(ovoL)canOconiOsi+s";
		
		System.out.println(ss.charAt(44));
		
		System.out.println(ss.indexOf('l'));
		System.out.println(ss.lastIndexOf("silico"));
		
		System.out.println(ss.substring(5));
		
		System.out.println(ss.substring(10, 16));
		
		System.out.println(ss.replaceAll("c", "*"));
		
		
		System.out.println(ss.replaceAll("silicon", "*"));
		
		System.out.println(ss.replaceAll("[^A-Za-z0-9]", "*"));
		
	}
}