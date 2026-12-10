package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestSetDemo2 {

	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>();

		set.add(18);
		set.add(7);
		set.add(45);
		set.add(96);
		set.add(37);

		set.add(34);
		set.add(24);
		set.add(28);
		set.add(22);
		set.add(16);

		set.add(43);
		set.add(38);
		set.add(7);
		set.add(3);

		set.add(null);

		System.out.println(set);
	}

}
