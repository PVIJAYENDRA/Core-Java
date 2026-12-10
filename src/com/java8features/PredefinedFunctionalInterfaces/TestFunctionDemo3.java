package com.java8features.PredefinedFunctionalInterfaces;

import java.util.function.Function;

public class TestFunctionDemo3 {

	public static void main(String[] args) {
		Function<Integer, Integer> f1 = (i) -> i * 4;
		Function<Integer, Integer> f2 = (i) -> i * i;

		System.out.println(f1.apply(2)); // 2 * 4 = 8

		System.out.println(f1.andThen(f2).apply(2));// 64 2 * 4 = 8 -> 8 * 8 = 64

		System.out.println(f1.compose(f2).apply(2));// 16 2 * 2 = 4 -> 4 * 4 = 16
		System.out.println(f2.andThen(f1).apply(2));

	}

}
