package com.langfundamentals;

import java.util.Scanner;

public class CarRentals {
	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("======================================================");
		System.out.println("Welcome to " + companyName());
		System.out.println();
		System.out.println("Company Name              : " + companyName());
		System.out.println("Fixed Rent Amount         : " + fixedRent());
		System.out.println("Enter no of days required : ");
		int days = sc.nextInt();
		System.out.println("Fixed Insurance Amount    : " + fixedInsurance());

		System.out.println("Total Cost : " + totalRent(days));
		
		sc.close();
	}

	String companyName() {
		return "ZoomCarRental";
	}

	int fixedRent() {
		return 1500;
	}

	int noOfDays(int days) {
		return days;
	}

	int fixedInsurance() {
		return 500;
	}

	int totalRent(int days) {
		return fixedRent() * noOfDays(days) + fixedInsurance();
	}

}
