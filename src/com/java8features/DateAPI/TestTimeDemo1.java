package com.java8features.DateAPI;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class TestTimeDemo1 {

	public static void main(String[] args) {
		String oldString = "18:30:45";

//		Immutable and Thread safe
		DateTimeFormatter oldFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
		DateTimeFormatter newFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);

//		String to Time
		LocalTime time = LocalTime.parse(oldString, oldFormatter);
		
//		Time to String
		String newString = time.format(newFormatter);
		
		System.out.println("oldString : " + oldString);
		System.out.println("newString : " + newString);
	}

}
