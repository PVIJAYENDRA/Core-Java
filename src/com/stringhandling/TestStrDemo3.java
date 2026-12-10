package com.stringhandling;


// String is Immutable which cannot alter once it's created but we can re-assigning the values.

//Q) Other than String, what are the classes are Immutable..?
//Ans) All Wrapper classes are Immutable  
// String with Concatenation
public class TestStrDemo3 {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		System.out.println(arr);
		
		String[] str = {"Apple", "Banana", "Carrot"};
		System.out.println(str);
		
		char[] ch = {'V', 'I', 'J', 'A', 'Y'};
		System.out.println(ch);
		
		String s1 = "Java";
		String s2 = "Vijay";
		
		s1 = s1.concat(s2);	
		System.out.println(s1);// JavaVijay
		
		
		String s3 = "Good";
		String s4 = "Morning";
		System.out.println(s3.concat(s4));// GoodMorning
		
		String s5 = "Java";
		String s6 = "is simple";
		String s7 = s5 + s6;
		System.out.println(s7); // Javais simple 
		
//		Q) What is difference between concat() and + ..?
//		Ans) concat() ->  Accepts String parameter only 
//		      +       ->  it perform String with data type give string only	
	}

}
