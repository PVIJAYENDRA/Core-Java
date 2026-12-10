package com.java8features.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TestStreamDemo2 {

	public static void main(String[] args) {
		
		long count = Stream.of("apple", "banana", "cherry", "Orange", "Grapes")
						.filter(a -> a.contains("a"))
						.count();
		
		System.out.println("Count : " + count);
       
		System.out.println("*********************");
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
		int min = numbers.stream()
				.filter(i -> i % 2 == 0)
				.map(n -> n * n)
				.reduce(Integer.MAX_VALUE, Integer::min);
		
		System.out.println("min value of elements : "+ min);
	}

}
