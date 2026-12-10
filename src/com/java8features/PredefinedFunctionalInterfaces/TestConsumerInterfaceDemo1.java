package com.java8features.PredefinedFunctionalInterfaces;

import java.util.function.Consumer;

public class TestConsumerInterfaceDemo1 {

	public static void main(String[] args) {
		Consumer<String> c1 = (s) -> System.out.println("welcome to vcube Mr: " + s);

		c1.accept("Vijayendra");

		Consumer<Integer> c2 = (a) -> {
			int sum = a + 150;
			System.out.println("Sum : " + sum);
		};

		c2.accept(850);
	}

}
