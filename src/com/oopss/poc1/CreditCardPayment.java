package com.oopss.poc1;

import java.util.Scanner;

public class CreditCardPayment implements Payment {
	
	static Scanner sc = new Scanner(System.in);
	
	long cardno ;
	int cvvpin;
	
	
	

	public CreditCardPayment(long cardno, int cvvpin) {
		this.cardno = cardno;
		this.cvvpin = cvvpin;
	}




	@Override
	public void makePayment() {
		System.out.println("Enter cardno : ");
		long no = sc.nextLong();
		
		System.out.println("Entet cvv pin : ");
		int pin = sc.nextInt();
		
		if(cardno == no && cvvpin == pin ) {
			Payment.displayMessage();
		}
	}

}
