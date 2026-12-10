package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestListDemo3 {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		
		list.add(6);
		list.add(3);
		list.add(14);
		list.add(5);
		list.add(18);
		list.set(3, 200);
		
		System.out.println(list);
		
//		list.remove(list.indexOf(6));
//		System.out.println(list);
		
//	    Iterator<Integer> itr = list.iterator();
//	    while(itr.hasNext()) {
//	    	System.out.println(itr.next());
//	    }
	    
//	    System.out.println("-------------------------");
//	    
//	    ListIterator listItr = list.listIterator();
//	    while(listItr.hasNext()) {
//	    	System.out.println(listItr.next());
//	    }
//	    
//	    System.out.println("*************************");
//	    while(listItr.hasPrevious()) {
//	    	System.out.println(listItr.previous());
//	    }
//	    
//	    
	    
		
		
		
	}

}
