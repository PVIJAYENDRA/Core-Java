package com.exception;

class Demo {
	private void s() {
		System.out.println("Hi");
	}

	void st() {
		s();
	}
}

public class TestCheckDemo3 {

	public static void main(String[] args) {
		Demo d = new Demo();
		d.st();
	}

}

