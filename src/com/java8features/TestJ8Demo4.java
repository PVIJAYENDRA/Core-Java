package com.java8features;

interface In4 {
	String welcome(String fname, String lname);
}

public class TestJ8Demo4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		In4 t = (fname, lname) -> {
			String fullname = fname + lname;
			return fullname;
		};

		System.out.println("Welcome mr/ms : " + t.welcome("Virat ", "Kohli"));
		System.out.println("main method started");
	}

}
