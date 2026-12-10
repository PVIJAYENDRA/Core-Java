package com.oopss.loanapp;

public class PersonalLoan extends LoanImpl {
	
	@Override
	public double getROI(int cibil) {
		System.out.println("getROI called from PersonalLoan");
		double roi = 16.0;

		if (cibil > 800 && cibil <= 900) {
			System.out.println("Excellent : Strong credit profile, best term loans");
			roi -= 6; // 10
		} else if (cibil > 760 && cibil <= 800) {
			System.out.println("Very Good : High approval chances, competetive rates.");
			roi -= 5; // 11
		} else if (cibil > 700 && cibil <= 760) {
			System.out.println("Good : Eligible for most loans with decent terms.");
			roi -= 4; // 12
		} else if (cibil > 600 && cibil <= 700) {
			System.out.println("Average : May get loans but at higher interest.");
			roi -= 3; // 13
		} else if (cibil >= 300 && cibil <= 600) {
			System.out.println("Poor : High risk; loan applications often rejected. ");
			roi -= 2; // 12
		} else {
			System.out.println("Invalid Cibil !!");
		}

		return roi;

	}


	@Override
	void hello() {
		System.out.println("Hello method called from Personal Loan !!");
	}

	void getPersonalLoanDocumentInfo() {
		System.out.println("ALl documents have been Receive Successfully !!");
	}

	public static void main(String[] args) {
		
		System.out.println("Welocme to Vcube Personal Loan Banking !!");
		
//		Scenario 4: 
//		By using Parent Object and Child Reference : 
//		It is a Compile time Error : We cannot Store PArent Object into CHild Reference 
//		CE : Type mismatch: cannot convert from Loan to PersonalLoan
//		in Java Down-casting is not possible directly, but namesake we can do with help of 
//		Explicit Type casting just for Compiler satisfaction, But we will get Runtime Exception saying that 
//		ClassCastException 
		
//		PersonalLoan pl2 = new Loan();

		PersonalLoan pl2 = (PersonalLoan)new LoanImpl();
		pl2.getCibiliScore();
		pl2.getPersonalLoanDocumentInfo();
		
//		Q) Can we store Child Object into Parent reference ..? 
//		Yes !! this process will consider as Up-casting.
//		Q) Why We need Up-casting ..? 
//		- To Achieve Abstraction with Dynamic Method Dispatching.

//		What is Dynamic Method Dispatching ..? 
//		- Whenever we create the child Object and store it into Parent reference 
//		we can access only Parent class functionalities but If the child class contains 
//		the same method created in the Parent(Overridden) then child class method only can execute is the process called DMD.

//		Why we need to DO Up-Casting with the Process of Dynamic Method Dispatching ..? 
//		To Achieve abstraction Java like, Create a interface and keep only abstract methods.
//		Where interface tells What to do but not how to do .. 
//		In java, Classes can implement the interface where interface methods overridden in classes.
//		List l = new ArrayList();

//		Scenario 3: 
//		By using child Object & Parent reference 
//		We can access only Parent class functionalities but it works on DMD. 
		LoanImpl l2 = new PersonalLoan();
//		CE : The method getPersonalLoanDocumentInfo() is undefined for the type Loan
//		l2.getPersonalLoanDocumentInfo();
		l2.hello();

//		Scenario 2: 
//		By using Parent Object & Parent reference 
//		We can access only Parent class functionalities
		LoanImpl l1 = new LoanImpl();

//		Scenario 1: 
//		By using Child Object & Child Reference
//		We can access both Parent & child class functionalities 
		PersonalLoan pl = new PersonalLoan();

		double salary = pl.getEmployeeSalary();
		int cibil = pl.getCibiliScore();

		if (salary >= 1000000.00 && (cibil >= 300 && cibil <= 900)) {
			System.out.println("Lets check more details : ");

			if (pl.isAadharValid() && pl.isPanValid() && pl.isPhoneValid()) {
				System.out.println("Congrtulations !! Your Personal Loan got approved !!");
				System.out.println("Your Loan Reate of interest is : " + pl.getROI(cibil));
				pl.getPersonalLoanDocumentInfo();
			} else {
				System.out.println("Something went wrong with oersonal Details !! Can you re check once ");
			}

		} else {
			System.out.println("Your Loan got rejected !!");
		}

	}

}
