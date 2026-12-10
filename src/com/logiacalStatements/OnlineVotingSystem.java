package com.logiacalStatements;

import java.util.Scanner;

public class OnlineVotingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter age : ");
		int age = sc.nextInt();

		if (age < 18) {
			System.out.println("Not eligible ");
		} else {
			System.out.println("Enter gender(M/F) : ");
			char c = sc.next().toUpperCase().charAt(0);

			if (c != 'M' && c != 'F') {
				System.out.println("Not eligible");
			} else {
				System.out.println("Enter voterId number : ");
				int voterId = sc.nextInt();
				System.out.println("7. MS DHONI");
				System.out.println("1. KL RAHUL");
				System.out.println("26. SURESH RAINA");
				System.out.println("45. ROHIT SHARMA");

				System.out.println("Enter cast to vote : ");
				int vote = sc.nextInt();

				if (vote == 7) {
					System.out.println(voterId + " is voted for MS DHONI");
				} else if (vote == 1) {
					System.out.println(voterId + " is voted for KL RAHUL");
				} else if (vote == 26) {
					System.out.println(voterId + " is voted for SURESH RAINA");
				} else if (vote == 45) {
					System.out.println(voterId + " is voted for ROHIT SHARMA");
				} else {
					System.out.println("Voted For NOTA");
				}

			}

		}
		sc.close();
	}

}
