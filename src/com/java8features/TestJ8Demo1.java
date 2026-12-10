package com.java8features;

interface In1 {
	void addition();
}

public class TestJ8Demo1 {

	public static void main(String[] args) {

		System.out.println("main method started");

		In1 i1 = () -> {
			System.out.println("addition method called");
		};
		i1.addition();

		System.out.println("main method ended");

	}

}
