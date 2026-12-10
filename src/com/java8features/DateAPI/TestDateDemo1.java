package com.java8features.DateAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestDateDemo1 {

	// Class-level constants
	static final String OLD_FORMAT = "dd/MM/yyyy";
	static final String NEW_FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) {
		String inputDate = "09/12/2026";

		// 1. Define the formatters
		DateTimeFormatter oldFormatter = DateTimeFormatter.ofPattern(OLD_FORMAT);
		DateTimeFormatter newFormatter = DateTimeFormatter.ofPattern(NEW_FORMAT);

		// 2. Parse the old string into a LocalDate and format it to the new pattern
		LocalDate date = LocalDate.parse(inputDate, oldFormatter);
		String outputDate = date.format(newFormatter);

		System.out.println("Original: " + inputDate);
		System.out.println("Converted: " + outputDate);
	}
}
