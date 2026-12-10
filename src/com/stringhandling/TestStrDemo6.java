package com.stringhandling;

public class TestStrDemo6 {

	public static void main(String[] args) {
		String str = "";
		String str1 = null;
		String str2 = " ";
		
		// empty line
		String str3 = new String();
		
//		Returns true if, and only if, length() is 0
		System.out.println(str.isEmpty());// true
		
//		Returns .true if the string is empty or contains only white space codepoints, 
//		otherwise false
		System.out.println(str.isBlank());// true
		
		
		System.out.println(str.isEmpty());// false
		System.out.println(str.isBlank());// true
		
		
		System.out.println(str3.isEmpty());// true
		System.out.println(str3.isBlank());// true
		
		
		System.out.println(str2.isEmpty());// NPE
		System.out.println(str2.isBlank());// NPE
	}

}
