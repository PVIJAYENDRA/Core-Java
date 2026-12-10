package com.java8features.streams;

import java.util.List;
import java.util.stream.Collectors;

public class TestStreamDemo1 {

	public static void main(String[] args) {
		List<Integer> list = List.of(10, 11, 14, 15, 16, 15,  45, 18, 16,  7, 13, 33, 3);
		List<Integer> result = list.stream()
				.filter(n -> n % 2 == 1)
				.sorted()
				.distinct()
				.collect(Collectors.toList());
		
		System.out.println(result);
	}

}
