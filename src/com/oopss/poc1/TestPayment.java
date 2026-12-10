package com.oopss.poc1;

public class TestPayment {

	public static void main(String[] args) {
//		
//		Payment p1 = new UPIPayment(12345);
//		p1.makePayment();
//		
		
		Payment p2 = new CreditCardPayment(123456789, 123);
		p2.makePayment();
		
		
		
	}

}
