package com.javaintro;

public class ATM {
    
	static String bankName = "SBI";
	
	String HolderName;
	long bankAccNumber;
	int balance;
	
	void deposit(int d) {
		balance = balance + d;
		System.out.println("Deposited Successfully to " + bankName +  " an amount of " + d);
	}
	
	void withdraw(int w) {
		balance = balance - w;
		
		System.out.println("Withdraw Successfully from " + bankName + " an amount of " + w );
	}
	
	void checkBalance() {
		System.out.println("Current Balance is : " + balance);
	}
	
	public static void main(String[] args) {
		ATM a = new ATM();
		a.HolderName = "Vijay";
		a.bankAccNumber = 1020305001;
		a.balance = 5000;
		System.out.println("Dear " + a.HolderName);
		a.checkBalance();
		a.withdraw(500);
		a.checkBalance();
		
		System.out.println();
		ATM b = new ATM();
		b.HolderName = "Ramu";
		b.bankAccNumber = 1020305002;
		b.balance = 20000;
		System.out.println("Dear " + b.HolderName);
		b.checkBalance();
		b.withdraw(5000);
		b.checkBalance();
		
		
	}

}
