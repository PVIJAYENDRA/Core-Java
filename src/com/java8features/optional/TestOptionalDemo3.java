package com.java8features.optional;

import java.util.Optional;

public class TestOptionalDemo3 {

	public static void main(String[] args) throws Exception {
		String name = null;
		String result = Optional.ofNullable(name).orElse("Guest");
		System.out.println(result);

		String name1 = null;
//		String result1 = Optional.ofNullable(name1).orElseThrow(() -> new Exception("value is not there"));
//		System.out.println(result1);

		String name2 = null;
		String rs = Optional.ofNullable(name2).orElseGet(() -> "Guest");
		System.out.println(rs);

		System.out.println("************");

		Optional<String> name3 = Optional.of("Vijay");
		System.out.println(name3.orElse(getDefaultName()));
		System.out.println(name3.orElseGet(() -> getDefaultName()));
	}

	public static String getDefaultName() {
		System.out.println("Creating default");
		return "Guest";
	}

}
