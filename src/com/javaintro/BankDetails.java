package com.javaintro;

public class BankDetails {
    String AccountHolderName;
    
    int BankBalance;
    static long AccountNumber = 62310100120L;
  
    
    {
    	AccountNumber++;
    }
    
    void show(){
    	System.out.println("AccountHolderName : " + AccountHolderName );
    	System.out.println("AccounterNumber : " + AccountNumber);
    	System.out.println("BankBalance : " + BankBalance);
    	System.out.println("---------------------------------------------");
    	
    }
    
	public static void main(String[] args) {
       BankDetails b1 = new BankDetails();
       b1.AccountHolderName = "Ajay";
       b1.BankBalance = 100000;
       b1.show();
       
       BankDetails b2 = new BankDetails();
       b2.AccountHolderName = "Babu";
       b2.BankBalance = 50000;
       b2.show();
       
       BankDetails b3 = new BankDetails();
       b3.AccountHolderName = "Sameul";
       b3.BankBalance = 300000;
       b3.show();
       
       
       
	}

}
