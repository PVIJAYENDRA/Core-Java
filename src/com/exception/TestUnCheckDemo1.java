package com.exception;

import java.util.Scanner;

public class TestUnCheckDemo1 {

	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter a num 1: ");
			int n1 = sc.nextInt();
			System.out.println("Enter a num 2: ");
			int n2 = sc.nextInt();
			int n3 = n1 / n2;
			
		}
		catch(Exception e) {
			System.out.println("In catch");
			e.printStackTrace();
		}
		finally {
			System.out.println("Resources are closed");
		}
	}

}
