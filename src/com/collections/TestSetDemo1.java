package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestSetDemo1 {

	public static void main(String[] args) {

//		Constructs a new, empty set; 
//		the backing HashMap instance has default initial capacity (16) and load factor (0.75).
		Set<Integer> set = new HashSet<>();

		set.add(18);// 2 --> 18 % 16 = 2   --> map.put(18, new Object())
		set.add(45);// 13 --> 45 % 16 = 13
		set.add(34);// 2 --> 34 % 16 = 2
		set.add(9);// 9 --> 9 % 16 = 9
		set.add(2); // 2 --> 2 % 16 = 2
		set.add(68);// 4 --> 68 % 16 = 4
		set.add(38);// 6 --> 38 % 16 = 6
		set.add(16);// 0 --> 16 % 16 = 0
		set.add(32);// 0 --> 32 % 16 = 0
		set.add(null); // 0 
		

		System.out.println(set); // 16 32 null 18 34 2 68 38 9 45
	}

}
