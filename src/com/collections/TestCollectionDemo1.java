package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
		Object[] arr = new Object[5];
		
		arr[0] = "Vijayendra";
		arr[1] = 101;
		arr[2] = 5.9;
		arr[3] = 75.5;
		arr[4] = "Vcube";
		
		System.out.println(Arrays.toString(arr));
		
//		Collection is raw type
		// References to generic type Collection<E> should be parameterized 
		Collection<Object> c = new ArrayList<>();
		
		c.add(400);
		c.add(500);
		c.add(600);
		
		c.add("Apple");
		c.add("Banana");
		c.add(18.50);
		
		System.out.println(c);
		
	}

}
