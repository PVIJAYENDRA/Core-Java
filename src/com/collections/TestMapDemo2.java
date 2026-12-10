package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo2 {

	public static void main(String[] args) {
		Map<String, String> map = new HashMap<>();

		map.put("TG", "Telagana");
		map.put("AP", "Andhra Pradesh");
		map.put("KA", "Karnataka");
		map.put("TN", "Tamil Nadu");
		map.put("KL", "Kerala");
		map.put("MH", "Maharashtra");
		map.put("GJ", "Gujarat");
		map.put("RJ", "Rajasthan");

		System.out.println(map.containsKey("MH"));
		System.out.println(map.get("KL"));

		System.out.println(map.containsValue("Kerala"));

		System.out.println(map.keySet()); // []
		System.out.println(map.values());// []

		System.out.println("----------------------------------");
		for (Map.Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		System.out.println("===================================");
		
		Set<Entry<String, String>> entries = map.entrySet();
		for(Entry<String, String> entry : entries) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
		

		System.out.println("-----------------------------------");
//		System.out.println(map);
	}

}
