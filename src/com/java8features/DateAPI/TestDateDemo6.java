package com.java8features.DateAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/*Question 8: Add 10 days to a given date
Input: 27/01/2004

Output: 06/02/2004*/
public class TestDateDemo6 {

	public static void main(String[] args) {

		String input = "27/01/2004";

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");

		LocalDate date = LocalDate.parse(input, formatter);

		LocalDate newDate = date.plusDays(10);

		System.out.println(newDate.format(formatter));
	}

}
