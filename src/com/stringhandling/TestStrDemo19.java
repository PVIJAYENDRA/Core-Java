package com.stringhandling;

public class TestStrDemo19 {

	
	// Empty capacity   --> 16
	// if added inside buffer   --> empty capacity + add_thing 
	// every append    --> Current Capacity * 2 + 2 
	public static void main(String[] args) {
		
		// empty buffer initial capacity is 16
		StringBuffer sb = new StringBuffer();
		System.out.println(sb.capacity()); // 16
		
		StringBuffer sb1 = new StringBuffer("Java");
		System.out.println(sb1.capacity());// 16 + 4
		
		StringBuffer sb2 = new StringBuffer("Vijayendra");
		System.out.println(sb2.capacity());// 16 = 10 
		
		
		StringBuffer sb3 = new StringBuffer();// 16
		sb3.append("VijayendraVijayendra"); // Current Capacity*2 + 2 
		System.out.println(sb3.capacity());
		
		
		StringBuffer sb4 = new StringBuffer();
		// 16 * 2 + 2  (max 32 only all additional characters add to 32 --> 32 + additional
		sb4.append("VijayendraVijayendraVijayendraVijayendra"); 
		System.out.println(sb4.capacity());
		
		StringBuffer sb5 = new StringBuffer();// 16
		sb5.append("SrikanthSrikanthSrikanthSrikanthSrikanth");//40
		sb5.append("SrikanthSrikanthSrikanthSrikanthSrikanthSrikanth");//88
		sb5.append("S");//178
		System.out.println(sb5.capacity());
		
		
		
		
	}

}
