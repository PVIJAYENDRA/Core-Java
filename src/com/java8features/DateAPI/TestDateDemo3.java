package com.java8features.DateAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class TestDateDemo3 {

	public static void main(String[] args) {

		String input = "27/01/2004";

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");

		LocalDate date = LocalDate.parse(input, formatter);
		
		// Approach 1
		System.out.println(date.getDayOfWeek());
		
		// Approach 2
		System.out.println(date.format(DateTimeFormatter.ofPattern("EEEE", Locale.ENGLISH)));
	}

}
