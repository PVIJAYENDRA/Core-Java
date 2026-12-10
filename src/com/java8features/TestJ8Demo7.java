package com.java8features;

//Anonymous Inner class vs Lambda Expression

//Anonymous Inner classes :- With these we can implement any of the methods implementation
//	Lambda Expression :- If only Functional Interface then only we can work it 
//      which means implement that method.

//Note :- If an anonymous inner class implements an interface that contains a 
//single abstract method then only we can replace that anonymous inner class with Lambda Expression

// 1) Anonymous inner class can extend Normal class
// 2) Anonymous inner class can extend Abstract class
// 3) Anonymous inner class can implement interfaces which contains any number of methods.
// 4) Lambda Expression can implement an interface which contains a single abstract method.
abstract class Test1 {
	abstract void method1();
}

public class TestJ8Demo7 {

	public static void main(String[] args) {

//		Anonymous Inner classes extends Test1 class(abstract class)
		Test1 t = new Test1() {
			@Override
			void method1() {
				System.out.println("method1 called");
			}

		};

	}

}
