package com.java8features.PredefinedFunctionalInterfaces;

import java.util.function.Predicate;

public class TestPredicateDemo1 {

	public static void main(String[] args) {

		Predicate<Integer> p1 = (i) -> i % 2 == 0;
		System.out.println(p1.test(10));

		Predicate<Integer> p2 = (a) -> a * a > 100;
		System.out.println(p2.test(10)); // false
		System.out.println(p2.test(11));// true

		System.out.println("******************************");
		Predicate<String> s = (str) -> str.length() > 8;
		System.out.println(s.test("Vijayendra"));

		System.out.println("---------------------------------");
		double[] marks = { 65, 75, 82, 56, 84, 99 };
		Predicate<Double> p3 = (m) -> m >= 75;

		for (double m : marks) {
			if (p3.test(m)) {
				System.out.println(m);
			}
		}
	}

}
