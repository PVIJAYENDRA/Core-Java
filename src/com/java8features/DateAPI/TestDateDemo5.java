package com.java8features.DateAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;


/*Question 7: Validate a given date
Input: 31/02/2025

Output: Invalid Date*/
public class TestDateDemo5 {

	public static void main(String[] args) {

		String input = "31/02/2025";

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

		try {

			LocalDate date = LocalDate.parse(input, formatter);

			System.out.println("Valid Date");

		} catch (DateTimeParseException e) {

			System.out.println("Invalid Date");
		}
	}

}
