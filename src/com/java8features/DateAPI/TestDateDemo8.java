package com.java8features.DateAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/*Compare two dates
Input:
27/01/2004
28/01/2004
	Output: Second date is greater
*/
public class TestDateDemo8 {

	public static void main(String[] args) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/uuuu");

        LocalDate date1 =
                LocalDate.parse("27/01/2004", formatter);

        LocalDate date2 =
                LocalDate.parse("28/01/2004", formatter);

        if (date1.isAfter(date2)) {

            System.out.println("First date is greater");

        } else if (date1.isBefore(date2)) {

            System.out.println("Second date is greater");

        } else {

            System.out.println("Both dates are equal");
        }
    }

}
