package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo {

	public static void main(String[] args) {
		
//		Constructs an empty list with an initial capacity of ten.
//		ArrayList   --> Re-sizable Array(DS)
		
//		Q1) While empty Object creating how much Capacity its creating internally ..?
//		Ans: 0
//		Whenever we are added first element then only, its creating capacity with 10
		
		
//		Q2)When we added 11th element what is next capacity ..?
//		ans: ((Current Capacity * 3) / 2) or Current Capacity + Half of the Current Capacity
		
		List<Integer> list = new ArrayList<>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(60);
		list.add(70);
		list.add(80);
		list.add(90);
		list.add(100);
		
		list.add(200);
		list.add(300);
		
		System.out.println(list);
	}

}
