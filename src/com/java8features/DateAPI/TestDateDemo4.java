package com.java8features.DateAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/*Question 6: Extract year from a given date
Input: 27/01/2004

Output: 2004*/
public class TestDateDemo4 {

	public static void main(String[] args) {

        String input = "27/01/2004";

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/uuuu");

        LocalDate date = LocalDate.parse(input, formatter);

        int year = date.getYear();

        System.out.println(year);
    }

}
