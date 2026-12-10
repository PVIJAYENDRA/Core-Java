package com.java8features;

interface In3 {
	int addition(int a, int b);
}

public class TestJ8Demo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		In3 i = (a, b) -> {
			return a + b;
		};

		System.out.println(i.addition(10, 100));

		System.out.println("main method ended");
	}

}
