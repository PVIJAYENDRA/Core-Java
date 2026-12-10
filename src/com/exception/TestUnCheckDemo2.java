package com.exception;

public class TestUnCheckDemo2 {

	public static void main(String[] args) {
		String str = "Vijay";
		
		try {
			char c = str.charAt(6);
		}
		catch(StringIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
	    finally {
	    	System.out.println("Resource are closed successfully ");
	    }
	}

}
