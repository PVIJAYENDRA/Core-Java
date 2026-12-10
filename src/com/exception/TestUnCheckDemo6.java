package com.exception;

public class TestUnCheckDemo6 {

	public static void main(String[] args) {
		String str = null;
		try {
			System.out.println(str.length());
		}
		catch(NullPointerException e) {
			System.out.println("Exception Handled");
		}
	}

}
