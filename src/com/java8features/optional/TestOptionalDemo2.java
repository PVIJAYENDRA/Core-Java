package com.java8features.optional;

import java.util.Optional;

public class TestOptionalDemo2 {

	public static void main(String[] args) {

		Optional<String> opt1 = Optional.ofNullable("Java");
		opt1.ifPresent(value -> System.out.println(value));

		System.out.println("*************");

		Optional<String> opt2 = Optional.ofNullable(null);
		opt2.ifPresent(value -> System.out.println(value));
		System.out.println("********************");

//		java.util.NoSuchElementException: No value present
		Optional<String> opt3 = Optional.empty();
//		System.out.println(opt.get());

		System.out.println("*****************");

		String[] names = { "Java", "React", "Servlets", null, "Jsp" };

		for (String name : names) {
			Optional<String> opt = Optional.ofNullable(name);
			if (opt.isPresent()) {
				System.out.println(opt.get());
			}
		}

	}

}
