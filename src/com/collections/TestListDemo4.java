package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo4 {

	public static void main(String[] args) {
		List<String> fruits = new ArrayList<>();
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Orange");
		fruits.add("Pineapple");
		System.out.println(fruits);
		
		List<String> vegetables = new ArrayList<>();
		vegetables.add("Tomato");
		vegetables.add("Potato");
		vegetables.add("Brinjal");
		vegetables.add("Carrot");
		vegetables.add("Banana");
		System.out.println(vegetables);
		
		
		// retrieve the common collection of elements from both collections.
		fruits.retainAll(vegetables);
		System.out.println(fruits);
		
		
		
		
	}

}
