package com.stringhandling;

public class TestStrDemo7 {

	public static void main(String[] args) {
		String s1 = "Java";// SCP
		String s2 = new String("Java");// Heap
		
		System.out.println(s1 == s2); // false
		
		
		
//		Returns a canonical representation for the string object.
		s2 = s2.intern();
		System.out.println(s1 == s2);// true
		
		
		String s3 = "Vijay";
		String s4 = new String("Vijay");
		
		System.out.println(s3 == s4);
		s3 = s3.intern();
		System.out.println(s3 == s4);
				
	}

}
