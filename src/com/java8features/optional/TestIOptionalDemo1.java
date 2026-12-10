package com.java8features.optional;

import java.util.Optional;

public class TestIOptionalDemo1 {

	public static void main(String[] args) {

		System.out.println("*********  CREATING OPTIONAL **************");
		String name1 = "Vijayendra";
		Optional<String> opt1 = Optional.of(name1);
		System.out.println(opt1);

		System.out.println("*****************");

		String name2 = null;
		Optional<String> opt2 = Optional.ofNullable(name2);
		System.out.println(opt2);

		System.out.println("*****************");

		Optional<String> opt3 = Optional.empty();
		System.out.println(opt3);
	}

}
