package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String : ");
		String s = sc.next();
		
		int[] arr = new int[26];
		
		for(int i = 0 ; i < s.length(); i++) {
			arr[s.charAt(i)-'a']++;
		}
		
		int max = -1;
		char maxChar = ' ';
		
		for(int i = 0 ; i < s.length(); i++) {
			if(arr[s.charAt(i)- 'a'] > max) {
				max = arr[s.charAt(i)- 'a'] ;
				maxChar = s.charAt(i);
			}
		}
		
		System.out.println("Max Char is : "+ maxChar);
	}

}
