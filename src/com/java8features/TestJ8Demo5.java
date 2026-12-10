package com.java8features;

// Functional interface WRT inheritance

@FunctionalInterface
interface In5 {
	void method1();
}

interface In6 extends In5 {
//	void method2();
}

public class TestJ8Demo5 {

	public static void main(String[] args) {
		In5 i6 = () -> {
			System.out.println("hello method1");
		};
		
		i6.method1();
	}

}
