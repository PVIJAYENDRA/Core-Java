package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		
		// 1 10 30 20 15 12 16 14 
		list.add(10);
		list.add(15);
		list.add(12);
		list.add(16);
		list.add(14);
		list.add(1, 20);
		list.add(0, 1);
		list.add(2, 30);
		list.add(10, 100); // IndexOutOfBoundsException
		
		list.add(null);
		list.add(null);
		list.add(null);
		
		System.out.println(list);
	}

}
