package com.stringhandling;

public class TestStrDemo13 {

	public static void main(String[] args) {
		String str = "Spring";
		
		System.out.println(str.substring(1)); // pring
		
		String str1 = "Vijay";
		// returns String
		System.out.println(str1.substring(1, 4)); // ija
		
		String str2 = "Vijayendra";
		// returns CharSequence
		System.out.println(str2.subSequence(1, 4));// ija
	}

}
