package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo4 {
    public static void main(String[] args) {
        Collection<String> fruits = new ArrayList<>();
        if (fruits.isEmpty()) {
            fruits.add("Apple");
            fruits.add("Banana");
            fruits.add("Strawberry");
            fruits.add("Grapes");
            fruits.add("Guava");
        }
        System.out.println(fruits);

        // scenario-1 : for-each loop
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        System.out.println("**********************");

        // scenario-2: using cursors with Iterator interface
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            String fruit = it.next(); // Call next() only ONCE per iteration
            if (fruit.equals("Banana")) {
                it.remove(); // Removes the current element ("Banana")
            } else {
                System.out.println(fruit); // Prints remaining fruits
            }
        }
        
        System.out.println("After removal: " + fruits);
        
//		Converting Collection to Array using toArray()
		
		Object[] objArr = fruits.toArray();
		for(Object obj : objArr) {
			System.out.println(obj);
		}
		
		String[] fruitsArray = {"Apple", "Banana", "Cherry"};
		 // Converts to a fully modifiable Collection (ArrayList)
        Collection<String> fruitsCollection = new ArrayList<>(Arrays.asList(fruitsArray));
    }
}
