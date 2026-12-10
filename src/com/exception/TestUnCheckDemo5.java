package com.exception;

public class TestUnCheckDemo5 {

	public static void main(String[] args) {
		
		try {
			Object value = "123"; // Actually a String, stored as Object
	        Integer number = (Integer) value; // Throws ClassCastException at runtime
		}
		catch(ClassCastException e) {
			System.out.println("In Catch");
		}
	}

}
