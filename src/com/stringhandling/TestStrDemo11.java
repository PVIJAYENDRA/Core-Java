package com.stringhandling;

public class TestStrDemo11 {

	public static void main(String[] args) {
		
//		Q) What is the replace() vs replaceAll() ..?
//		Ans) replace()      ->   work with characters and Strings
//		     replaceAll()   -> work with regular expressions
		
		String str = "Vijayendra Java";	
		System.out.println(str.replace("Java", "Spring"));
		System.out.println(str.replace('a', 'A'));
		
		String str1 = "Vcube Java fee is 500000";
		System.out.println(str1.replaceFirst("\\D", "X"));
		System.out.println(str1.replaceAll("\\d", "X"));
		
		
	}

}
