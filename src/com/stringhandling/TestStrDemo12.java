package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Phone number : ");
		String phone = sc.next();
		System.out.println(phone.matches("^[6-9][0-9]{9}$"));
		
		System.out.println("Enter a Aadhar Number : ");
		String aadhar = sc.next();
		System.out.println(aadhar.matches("[3-9][0-9]{11}"));
		
		//ABCDE1234A
		System.out.println("Enter a PAN number : ");
		String pan = sc.next();
		System.out.println(pan.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}$"));
		
		
	}

}
