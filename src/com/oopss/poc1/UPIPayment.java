package com.oopss.poc1;

import java.util.Scanner;

public class UPIPayment implements Payment{
	
	static Scanner sc = new Scanner(System.in);
	int upiId;
	
	UPIPayment(int upiId){
		this.upiId = upiId;
	}
	
	public void makePayment() {
		System.out.println("Enter uid :");
	    int uId = sc.nextInt();
	    
	    if(upiId == uId) {
	    	Payment.displayMessage();
	    }
	}

}
