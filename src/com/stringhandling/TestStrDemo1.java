package com.stringhandling;

public class TestStrDemo1 {

	public static void main(String[] args) {
		
		// String Literals --> String Constant Pool -->  will create 1 object.
		String s1 = "Java"; 
		
		// 0 objects
		String s2 = "Java";
		
		// 0 objects
		String s3 = "Java";
		
		// 0 objects
		String s4 = "Java";

	 	System.out.println(s1==s2);
	 	System.out.println(s2 == s3);
	 	System.out.println(s1);
	 	System.out.println(s2);
	 	System.out.println(s3);
	 	System.out.println(s4);
	 	
	 	System.out.println("********************************");
	 	
	 	//Re-assigning the value 
	 	s2 = "Spring";
		System.out.println(s1);
	 	System.out.println(s2);
	 	System.out.println(s3);
	 	System.out.println(s4);
	 	
	 	
	
		
		
		
		// variable reference to SCP which is stored in heap.
		// if not exist in it create inside.
		String s= s2.intern();
	}

}
