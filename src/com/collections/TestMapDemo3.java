package com.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo3 {

	public static void main(String[] args) {
		Map<String, String> map = new HashMap<>();

		map.put("IN", "India");
		map.put("US", "United States");
		map.put("UK", "United Kingdom");
		map.put("AU", "Australia");
		map.put("SR", "Srilanka");

//		the previous value associated with key , or null 
//		if there was no mapping for key 
		System.out.println(map.put("JP", "Japan"));
		System.out.println(map.put("US", "USA"));
		System.out.println(map);

		Set<Entry<String, String>> entries = map.entrySet();
		for (Entry<String, String> entry : entries) {
			System.out.println(entry);
//			System.out.println(entry.getKey() + "-" + entry.getValue());
		}
	}

}
