package com.logiacalStatements;

import java.util.Scanner;

public class ElectricityBillCalculation {
	static int unitsConsumed;
	static int totalElectrcityBill;
	static int ratePerUnit;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("1. Domestic ");
		System.out.println("2. Commercial ");

		System.out.println("Enter connection : ");
		int connectionType = sc.nextInt();
		if (connectionType == 1) {
			System.out.println("Enter units consumed ");
			int units = sc.nextInt();
			unitsConsumed = units;
			if (units > 0 && units <= 300) {
				totalElectrcityBill = units * 2;
				ratePerUnit = 2;
			} else if (units > 300) {
				totalElectrcityBill = units * 3;
				ratePerUnit = 3;
			} else {
				System.out.println("Pls enter invalid units..");
			}

			unitsConsumed = units;

		}

		else if (connectionType == 2) {
			System.out.println("Enter units consumed ");
			int units = sc.nextInt();
			unitsConsumed = units;
			if (units > 0 && units <= 100) {
				totalElectrcityBill = units * 4;

				ratePerUnit = 4;
			} else if (units > 100 && units <= 300) {
				totalElectrcityBill = units * 6;
				ratePerUnit = 6;
			} else if (units > 300) {
				totalElectrcityBill = units * 8;
				ratePerUnit = 8;
			} else {
				System.out.println("Pls enter invalid units..");
			}

		}

		System.out.println("=============================================");
		System.out.println("               Total Details                    ");
		System.out.println("=============================================");
		System.out.println("Connection Type        : " + connectionType);
		System.out.println("Units                  : " + unitsConsumed);
		System.out.println("Rate per Unit          : " + ratePerUnit);
		System.out.println("Total Electricity Bill : " + totalElectrcityBill);
		
		sc.close();

	}

}
