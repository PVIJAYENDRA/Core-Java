package com.oopss.poc1;

public interface Payment {
	void makePayment();
	
	static void displayMessage() {
		System.out.println("Payment is successful");
	}

}
