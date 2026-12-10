package com.java8features.PredefinedFunctionalInterfaces;

import java.util.Random;
import java.util.function.Supplier;

// Math.random() --> Returns double value with positive sign, 
//	greater than or equal to 0.0 and less than 1.0 
//	0.0 to 0.9 

public class TestSupplierDemo2 {

	public static void main(String[] args) {
		
		Supplier<String> s1 = () -> {
			
			String otp = "";
			for(int i = 1; i <= 6 ; i++) {
				otp = otp + (int)(Math.random() * 10);
			}
			return otp ;
		};
		
		System.out.println(s1.get());
	}

	
}
