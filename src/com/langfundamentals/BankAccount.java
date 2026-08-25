package com.langfundamentals;

// Topic constraint: Class name must match the requirement
public class BankAccount {
    // Instance Variables
    long accountNumber;
    String customerName;
    double balance;

    // Method 1: deposit (Fixed typo from 'depoist')
    double deposit(double amount) {
        balance = balance + amount;
        return balance;
    }

    // Method 2: withdraw
    double withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient funds to withdraw");
        }
        return balance;
    }

    // Method 3: transfer (Passing another BankAccount object reference)
    void transfer(double amount, BankAccount receiver) {
        if (balance >= amount) {
            balance = balance - amount;
            receiver.balance = receiver.balance + amount;
            System.out.println("Dear SBI customer your a/c no. " + accountNumber + " is debited by Rs." + amount + ". Remaining balance: " + balance);
            System.out.println("Dear SBI customer your a/c no. " + receiver.accountNumber + " is credited by Rs." + amount + ". Current balance: " + receiver.balance);
        } else {
            System.out.println("Transfer failed due to insufficient funds.");
        }
    }

    // Method 4: calculateInterest
    double calculateInterest(double rate) {
        return (balance * rate) / 100;
    }

    public static void main(String[] args) {
        // Creating first object using default constructor
        BankAccount t1 = new BankAccount();
        t1.accountNumber = 12345671;
        t1.customerName = "PATHIPATI VIJAYENDRA";
        t1.balance = 35000;

        // Creating second object using default constructor
        BankAccount t2 = new BankAccount();
        t2.accountNumber = 12345685;
        t2.customerName = "PATHIPATI CHIRANJEEVI";
        t2.balance = 90000;

        // Invoking methods as per case study requirements
        t1.transfer(5000, t2);
        t1.withdraw(15000);
        t2.withdraw(25000);

        // Calculating interest (Fixed bug: t2 calculates its own interest)
        double customer1Rate = t1.calculateInterest(6);
        double customer2Rate = t2.calculateInterest(4); 

        // Printing details
        System.out.println("===============================================");
        System.out.println("Account Details Info ");
        System.out.println("AccountNumber   : " + t1.accountNumber);
        System.out.println("Customer Name   : " + t1.customerName);
        System.out.println("Current Balance : " + t1.balance);
        System.out.println("Interest Amount : " + customer1Rate);
        
        System.out.println("==============================================");
        System.out.println("Account Details Info ");
        System.out.println("AccountNumber   : " + t2.accountNumber);
        System.out.println("Customer Name   : " + t2.customerName);
        System.out.println("Current Balance : " + t2.balance);
        System.out.println("Interest Amount : " + customer2Rate);
    }
}
