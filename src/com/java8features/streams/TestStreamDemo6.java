package com.java8features.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class TestStreamDemo6 {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(50, 10, 40, 20, 30);
		
		Optional<Integer> max = numbers.stream()
									.max(Integer::compareTo);
		
		System.out.println(max.get());
	}

}
