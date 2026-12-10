package com.java8features.PredefinedFunctionalInterfaces;

import java.util.function.BiFunction;
import java.util.function.IntFunction;

public class TestBiFunctionDemo1 {

	public static void main(String[] args) {
		BiFunction<Integer, Integer, Integer> bif = (i, j) -> i * j;
		System.out.println(bif.apply(10, 15));
		
		BiFunction<String, String, Integer> bif2 = (s1, s2) ->s1.length() + s2.length();
		System.out.println(bif2.apply("Pathipati", "Vijayendra"));
		
		
		IntFunction<Integer> bif3 = (i) -> i * 27;
		System.out.println(bif3.apply(2));
	}

}
