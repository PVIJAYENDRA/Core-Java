package com.stringhandling;

public class TestStrDemo8 {

	public static void main(String[] args) {
		String s1 = "Java is simple in Vcube in kukutpally JNTU";
		
		// first occurrence of 'a' character
		System.out.println(s1.indexOf('a'));
		
		// Second occurrence of 'a' character index
		System.out.println(s1.indexOf('a',s1.indexOf('a') + 1));
		
		// Third occurrence of 'a' character index
		System.out.println(s1.indexOf('a', s1.indexOf('a',s1.indexOf('a') + 1) + 1));
		
		
		System.out.println(s1.indexOf("in"));
		System.out.println(s1.indexOf("in", s1.indexOf("in") + 1));
		
		System.out.println(s1.indexOf('z'));
	}

}
