package com.java8features.PredefinedFunctionalInterfaces;

import java.util.function.BiPredicate;
import java.util.function.IntPredicate;
import java.util.function.LongPredicate;

public class TestBiPredicateDemo1 {

	public static void main(String[] args) {
		BiPredicate<Integer, Integer> p1 = (x, y) -> (x + y) % 2 == 0;

		System.out.println(p1.test(10, 18));

		BiPredicate<String, String> p2 = (s1, s2) -> s1.concat(s2).length() > 15;
		System.out.println(p2.test("Virat", "Rohit Sharma"));

		IntPredicate ip = (i) -> i % 2 == 0;
		System.out.println(ip.test(33));

		LongPredicate lp = (i) -> i * i > 100;
		System.out.println(lp.test(9));
	}

}
