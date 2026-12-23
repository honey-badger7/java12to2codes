package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ListEx {
	public static void main(String[] args) {
		List<Integer> list=new LinkedList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(30);
		
		System.out.println(list);
		
		List<Integer> dummy=List.of(10,20,30,10,20,30,10,20,30);
		
		List<Integer> dummy3=Arrays.asList(6,4,58,2,4,7,3);
		
	
		List<Integer> list2=new ArrayList<Integer>(List.of(10,20,30,10,20,30,10,20,30));
		
		list.addAll(2,dummy3);
		
		System.out.println(list);
		
		List<Integer> nums=new ArrayList<Integer>(List.of(10,20,30,900));
		
		
		System.out.println(list.containsAll(nums));
		
		System.out.println(list.contains(6));
		
		
		
		
//		System.out.println(list.indexOf(4));
//		System.out.println(list.lastIndexOf(4));
		
//		System.out.println(list.remove((Integer)158));
//		System.out.println(list.remove(15));
		
		System.out.println(list.removeAll(nums));
		
//		System.out.println(list.retainAll(nums));
		System.out.println(list);
//		
//		Object[] arr=list.toArray();
//		
//		Integer[] integers=list.toArray(new Integer[0]);
//		System.out.println(list);
//		
//		for(int i=0;i<integers.length;i++) {
//			System.out.println(integers[i]);
//		}
		
		
		
//		//for loop
//		for(int i=0;i<list.size();i++) {
//			System.out.print(list.get(i)+", ");
//		}
//		System.out.println();
//		
//		//for each
//		for(Integer i:list) {
//			System.out.print(i+"|");
//		}
		
		
//		//iterator
//		Iterator<Integer> itr=list.iterator();
//		
//		while(itr.hasNext())
//		System.out.println(itr.next());
		
		
		//listIterator
		ListIterator<Integer> lisItr=list.listIterator(3);
		
		while(lisItr.hasNext()) {
			System.out.print(lisItr.next()+", ");
		}
		
		System.out.println();
		
		while(lisItr.hasPrevious()) System.out.println(lisItr.previous());
		
		
		

	}

}
