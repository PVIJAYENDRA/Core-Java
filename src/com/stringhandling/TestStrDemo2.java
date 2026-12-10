package com.stringhandling;

public class TestStrDemo2 {

	public static void main(String[] args) {

		String s1 = new String();

//		Initializes a newly created String object 
//		so that it represents an empty character sequence.	
		System.out.println(s1);

//	   String with new keyword	
//		Whenever we created String with new keyword, 
//		it creates 2 objects.
//		one is in Heap space directly pointing to heap space object.
//		another one is in SCP reference not pointing
		String s2 = new String("Vijayendra");// 2 Objects

		String s3 = "Vijayendra";// 0 Objects

		String s4 = new String("Vijayendra");// 1 Object created in heap only

		System.out.println(s2 == s3);
		System.out.println(s3 == s4);

	}

}
