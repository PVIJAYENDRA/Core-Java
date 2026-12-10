package com.exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnCheckDemo4 {

	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter a num : ");
			int num = sc.nextInt();	
			
		}
		catch(InputMismatchException e) {
			e.printStackTrace();
		}
	}

}
