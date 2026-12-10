package com.java8features.DateAPI;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

public class TestDateDemo2 {

	static final String OLD_FORMAT = "dd/MM/yyyy";
	static final String NEW_FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) throws ParseException {

		String oldDateString = "27/01/2004";

		SimpleDateFormat sdf = new SimpleDateFormat(OLD_FORMAT);

		Date d = sdf.parse(oldDateString);

		sdf.applyPattern(NEW_FORMAT);

		String newDateString = sdf.format(d);

		System.out.println("Old Date : " + oldDateString);
		System.out.println("New Date : " + newDateString);
	}
}
