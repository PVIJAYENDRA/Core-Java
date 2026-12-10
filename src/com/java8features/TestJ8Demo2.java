package com.java8features;

// Lambda Expression vs Multi-threading
public class TestJ8Demo2 {
	void welcome() {
		System.out.println("Welcome method called");
	}

	public static void main(String[] args) {

		System.out.println("main method started");

		Runnable m = () -> {
			System.out.println("run method called ");
			TestJ8Demo2 t = new TestJ8Demo2();
			t.welcome();
			for (int i = 0; i < 10; i++) {
				System.out.println("run : " + i);
			}
		};

		Thread t = new Thread(m);
		t.start();

		for (int i = 0; i < 10; i++) {
			System.out.println("main : " + i);
		}
		System.out.println("main method ended");
	}

}
