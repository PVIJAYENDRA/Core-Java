package com.java8features.DateAPI;

import java.time.LocalDate;
import java.time.Period;

/*Find the difference between two dates
Input:
01/01/2025
10/01/2025
	Output: 9 days
*/
public class TestDateDemo7 {

	public static void main(String[] args) {

        LocalDate date1 = LocalDate.of(2025, 1, 1);
        LocalDate date2 = LocalDate.of(2025, 1, 10);

        Period period = Period.between(date1, date2);

        System.out.println(period.getDays());
    }

}
