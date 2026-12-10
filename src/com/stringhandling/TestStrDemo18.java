package com.stringhandling;

public class TestStrDemo18 {

	public static void main(String[] args) {
		String s1 = new String("Vijayendra");
		System.out.println(s1);

   
//		String is Immutable(cannot change the value)
		String s2 = "Java";
		s2.concat("Vijay");
		System.out.println(s2);

//		StringBuffer and StringBuilder are mutable ( can change the value with one object )

//		StringBuffer methods are synchronized & Thread-safe --> slower performance

//		StringBuilder methods are non-synchronized & not a Thread safe --> faster than a StringBuffer

//		Type mismatch: cannot convert from String to StringBuffer	
//		StringBuffer sb1 = "Vijayendra";// String Literal cannot convert to StringBuffer
		StringBuffer sb = new StringBuffer("Java");
		System.out.println(sb);
		
		sb.append("Vcube");
		sb.append("JNTU");
		sb.append("Hyd");
		
		System.out.println(sb);
		
		
		StringBuilder sbb = new StringBuilder("Vijayendra");
		System.out.println(sbb);
		sbb.append("Pathipati");
		System.out.println(sbb);
		
	}

}
