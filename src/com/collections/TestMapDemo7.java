package com.collections;

import java.util.Hashtable;
import java.util.Map;

// HashMap  vs   Hashtable
//HashMap can allow both key and values as null but for key only once, but values can be any number of times.
//Hashtable cannot allow null keys and values.
//If we try to access we will get RE : NullPointerException
// HashMap is Not-Synchronized where as Hashtable is legacy and it is Synchronized. 
public class TestMapDemo7 {

	public static void main(String[] args) {
		Map<String, Float> map = new Hashtable<>();
		
		map.put("Prabhas", 6.3F);
		map.put("Pavan Kalyan", 6.0F);
		map.put("Chiranjeevi", 6.2F);
		map.put("Allu Arjun", 5.9F);
//		map.put(null, 5.5F);
//		map.put(null, 5.6F);
//		map.put("Vijayendra", null);
//		map.put("Ramu", null);
		
		System.out.println(map);
	}

}
