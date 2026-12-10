package com.collections;

import java.util.LinkedList;
import java.util.List;

public class TestLinkedListDemo1 {

	public static void main(String[] args) {
		List<Integer> list = new LinkedList<>();
		
		list.add(10);
		list.add(30);
		list.add(40);
		list.add(70);
		
		list.add(60);
		
		System.out.println(list);
	}

}
