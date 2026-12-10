package com.stringhandling;

public class TestStrDemo20 {

	public static void main(String[] args) {
		StringBuffer str = new StringBuffer("Vijayendra");
		
		System.out.println(str.delete(1, 5));
		
//		System.out.println(str.deleteCharAt(8));
		
		
		char[] ch = new char[10];
		StringBuffer sb = new StringBuffer("java is simple in vcube");
		sb.getChars(0, 5, ch, 0);
		System.out.println(ch);
	}

}
