package com.collections;

import java.util.ArrayList;
import java.util.Collection;

//By default hashCode value for the empty collection is 1 
//Eventhough both collection contain same elements
// Their hashCode are different because List hashCode() considers element order.
// Example:  
//	[10, 20, 20]	-->  40051
//	[10, 30, 20]    -->  40351
public class TestCollectionDemo3 {

	public static void main(String[] args) {
		System.out.println("****************Integer********************");
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10); // 31 * 1 + 10 = 41
		c1.add(20); // 31 * 41 + 20 = 1291
		c1.add(30); // 31 * 1291 + 30 = 40,051

		System.out.println(c1.hashCode());
		System.out.println(c1);

		Collection<Integer> c2 = new ArrayList<>();
		c2.add(10); // 31 * 1 + 10 = 41
		c2.add(30); // 31 * 41 + 30 = 1301
		c2.add(20); // 31 * 1301 + 20 = 40,351

		System.out.println(c2.hashCode());
		System.out.println(c2);

		System.out.println(c1.equals(c2));

		System.out.println("******************************************");
		System.out.println("****************String********************");
		Collection<String> c3 = new ArrayList<>();
//		A -> 65  -->  31 * 0 + 65 = 65
//		b -> 98 --> 31 * 65 + 98 = 2113
//	    c  ->  99 -->  31 * 2113 + 99 = 65602
		c3.add("Abc");
		System.out.println(c3.hashCode());
		System.out.println(c3);
	}

}
