package com.collections;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

// HashMap vs IdentityHashMap 
// String Literals
// String Objects

// When we work with HashMap internally it checks equals method if s1 and s2 both values are same or not.
// When we work with IdentityHashMap internally checks == operator, So s1 and s2 both values are same or not.
public class TestMapDemo5 {

	public static void main(String[] args) {

		HashMap<String, String> map = new HashMap<>();

		String s1 = "Java";
		String s2 = "Java";

		String s3 = new String("Java");
		String s4 = new String("Java");

		map.put(s1, "is tough");
		map.put(s2, "is simple");
		System.out.println(map.get(s1));
		System.out.println(map);
		System.out.println("------------------------------------");

		Map<String, String> map1 = new IdentityHashMap<>();

		String str1 = "Java";
		String str2 = "Java";

		String str3 = new String("Java");
		String str4 = new String("Java");

		map1.put(str1, "is tough");
		map1.put(str2, "is simple");
		System.out.println(map1.get(str1));
		System.out.println(map1);

	}

}
