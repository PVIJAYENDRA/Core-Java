package com.langfundamentals.constructors;

public class BankAccount {
	long accountNumber;
	String accountHolderName;
	int balance;
	String branch;
	
	public BankAccount(long accountNumber, String accountHolderName, int balance, String branch) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.branch = branch;
	}
	
	public BankAccount(BankAccount b1, int balance, String branch) {
		this.accountNumber = b1.accountNumber;
		this.accountHolderName = b1.accountHolderName;
		this.balance = balance;
		this.branch = branch;
		
 	}

	 
	void displayAccountdetails() {
		System.out.println("Account Number : "+ accountNumber);
		System.out.println("Account Holder Name : "+ accountHolderName);
		System.out.println("Balance : "+ balance);
		System.out.println("Branch : "+ branch);
		System.out.println("----------------------------------------------");
	}
	
	public static void main(String[] args) {
        BankAccount b1 = new BankAccount(123456791 , "Vijayendra", 45000, "Town Branch");
        b1.displayAccountdetails();
        
        BankAccount b2 = new BankAccount(b1 , 70000, "Maddiralapadu");
        b2.displayAccountdetails();
	}

}
