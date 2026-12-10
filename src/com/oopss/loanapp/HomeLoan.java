package com.oopss.loanapp;

public class HomeLoan extends LoanImpl{

	public static void main(String[] args) {

		HomeLoan hl = new HomeLoan();

		if (hl.getEmployeeSalary() > 500000.00 && hl.getCibiliScore() >= 300 && hl.getCibiliScore() <= 900) {
			System.out.println("Lets check more details for Home Loan ");

			if (hl.isAadharValid() && hl.isPanValid() && hl.isPhoneValid()) {
				System.out.println("Congrulations Your Home Loan got apporved : ");
				System.out.println("Home Loan ROI is : " + hl.getROI(hl.getCibiliScore()));
			} else {
				System.out.println("Something Went wrong with personal details!");
			}

		} else {
			System.out.println("Home Loan got rejected ");
		}

	}

}
