package com.java8features.PredefinedFunctionalInterfaces;

import java.util.function.Function;

public class TestFunctionDemo1 {

	public static void main(String[] args) {
		Function<Integer, Integer> f1 = (x) -> x * 5;
		System.out.println(f1.apply(20));

		Function<String, Integer> f2 = (s) -> s.length();
		System.out.println(f2.apply("Vijayendra"));

		Function<String, String> f3 = (s) -> s.toUpperCase().substring(0, 5);
		System.out.println(f3.apply("Good morning guys hava a nice day !!"));

		Function<Integer, String> f4 = (i) -> Integer.toString(i);
		System.out.println(f4.apply(4567));
	}

}
