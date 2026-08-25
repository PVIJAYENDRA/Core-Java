package com.langfundamentals;

// char Literals , boolean literals & null literals

public class TestLiteralsDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
// 		For every Object we can store null literal directly
//		if we want to declare object with empty then will use null literal
		String s = null;
		TestDataTypeDemo3 t = null;
		char c1 = 'A';// Single Quote Characters
		char c2 = 65;// ASCII values
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println('\u0020');
		System.out.println('\u0040');

		System.out.println("main method ended");

	}

}
