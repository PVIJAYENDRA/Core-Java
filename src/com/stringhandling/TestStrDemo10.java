package com.stringhandling;

public class TestStrDemo10 {

	public static void main(String[] args) {
		String str = String.join("-", "Today", "weather", "is", "good");
		System.out.println(str);

		String str1 = "Java is simple at Vcube";

		String[] words = str1.split(" ");
		for (String word : words) {
			System.out.println(word);
		}
		
		String[] wd = str1.split(" ", 3);
		for (String word : wd ) {
			System.out.println(word);
		}

	}

}
