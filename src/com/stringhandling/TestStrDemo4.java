package com.stringhandling;

public class TestStrDemo4 {

	public static void main(String[] args) {
		String str = "Vijayendra";
		
		// tells the ASCII code value of character..
		System.out.println(str.codePointAt(7)); // a
		
		System.out.println(str.codePointBefore(1)); // 65 + 21 = 86
		
		System.out.println(str.codePointCount(1, 9));
		
		String str1 = "Akash";
		String str2 = "Adil";
		
		System.out.println(str1.compareTo(str2));
		
		
		String str3 = "Java";
		String str4 = "java";
		System.out.println(str3.compareTo(str4));
		System.out.println(str3.compareToIgnoreCase(str4));
		
		String str5 = "Vijayendra";
		String str6 = "Vijay";
		System.out.println(str5.compareTo(str6));
		System.out.println(str5.compareToIgnoreCase(str6));
		
		
	}

}
