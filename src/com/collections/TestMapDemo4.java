package com.collections;

import java.util.HashMap;
import java.util.Map;

// WAP to print Occurrence of the each character ..?
// Input is : Java
// Output :  J = 1 a = 2 v = 1
public class TestMapDemo4 {

	public static void main(String[] args) {

		String s = "Java";
		Map<Character, Integer> map = new HashMap<>();

		for (char c : s.toCharArray()) {
			if (!map.containsKey(c)) {
				map.put(c, 1);
			} else {
				map.put(c, map.get(c) + 1);
			}
		}

		int maxFreq = -1;
		char c = ' ';
		System.out.println(map);
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			char key = entry.getKey();
			int value = entry.getValue();
			if (value > maxFreq) {
				maxFreq = value;
				c = key;
			}
		}
		System.out.println("Maximum Occurrence character is : " + c);
	}

}
