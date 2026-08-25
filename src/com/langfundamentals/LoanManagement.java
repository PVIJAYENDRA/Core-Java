package com.langfundamentals;

public class LoanManagement {

	String customerName;
	int LoanAmount;
	int interestRate;
	int Loantenure;

	int calculateInterest(int loan, int rate) {
		int SI = (loan * rate *  Loantenure) / 100;
		return SI;
	}

	int calculateTotalAmount(int interestAmount) {
		return LoanAmount + interestAmount;
	}

	int calculateMonthlyEMI(int tpay, int tenure) {
		return tpay / (tenure * 12);
	}

	void displayLoanSummary(int tAmount, int interest, int emi) {
		System.out.println("=================================================");
		System.out.println("============ Loan Summary ===============");
		System.out.println("Customer Name : " + customerName);
		System.out.println("Loan Amount : " + LoanAmount);
		System.out.println("Total Amount to Pay : " + tAmount);
		System.out.println("Interest Rate : " + interest);
		System.out.println("Time Duration(in Years) : " + Loantenure);
		System.out.println("Total Payable Monthly EMI : " + emi);
		System.out.println("=================================================");

	}

	public static void main(String[] args) {
		LoanManagement lm1 = new LoanManagement();
		lm1.customerName = "Vijay";
		lm1.LoanAmount = 50000;

		lm1.interestRate = 7;
		lm1.Loantenure = 5;

		int interestAmount1 = lm1.calculateInterest(lm1.LoanAmount, lm1.interestRate);
		int totalAmount1 = lm1.calculateTotalAmount(interestAmount1);
		int monthlyEMI = lm1.calculateMonthlyEMI(totalAmount1, lm1.Loantenure);
		lm1.displayLoanSummary(totalAmount1, lm1.interestRate, monthlyEMI);
		

		LoanManagement lm2 = new LoanManagement();
		lm2.customerName = "Raju";
		lm2.LoanAmount = 70000;

		lm2.interestRate = 5;
		lm2.Loantenure = 3;

		int interestAmount2 = lm2.calculateInterest(lm2.LoanAmount, lm2.interestRate);
		int totalAmount2 = lm2.calculateTotalAmount(interestAmount2);
		int monthEMI = lm2.calculateMonthlyEMI(totalAmount2, lm2.Loantenure);
		lm2.displayLoanSummary(totalAmount2, lm2.interestRate, monthEMI);

	}

}
