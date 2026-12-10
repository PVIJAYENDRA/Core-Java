package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a first String  ");
		String s1 = sc.next();
		
		System.out.println("Enter a second String ");
		String s2 = sc.next();
		
		
		int[] c = new int[26];
		
		for(int i = 0 ; i < s1.length(); i++) {
			c[s1.charAt(i)-'a']++;
			c[s2.charAt(i)-'a']--;
		}
		
		boolean anagram = true;
		for(int i = 0 ; i < 26; i++) {
			if(c[i] != 0) {
				anagram = false;
			}
		}
		
		if(anagram) {
			System.out.println("Both Strings are anagrams");
		}
		else {
			System.out.println("Both are not anagrams");
		}
		
		sc.close();
	}

}
