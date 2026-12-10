package com.oopss.loanapp;

// By default interface methods are public & abstract
// By default interface variables are public static final
public interface Loan {
	double getEmployeeSalary();
	
	int getCibiliScore();
	
	double getROI(int cibil);
	
	boolean isAadharValid();
	
	boolean isPanValid();
	
	boolean isPhoneValid();
}
