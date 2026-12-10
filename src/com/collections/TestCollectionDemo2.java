package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		
		boys.add("Ajay");
		boys.add("Bhanu");
		boys.add("Charan");
		boys.add("Dinesh");
		
		Collection<String> girls = new ArrayList<String>();
		
		girls.add("Anitha");
		girls.add("Bindu");
		girls.add("Chandini");
		girls.add("Faida");
		
		Collection<String> students = new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);
		
//		boys.clear();
        
		System.out.println("******************************");
		System.out.println(students);
		System.out.println(boys);
		
		System.out.println(students.contains("Bhanu")); // true
		System.out.println(students.contains("Teja"));// false
		
//		Returns true if this collection contains all of the elements in the specified collection.
		System.out.println(students.containsAll(girls));// true
		System.out.println(boys);
		boys.add("Srikanth");
		System.out.println(students.containsAll(boys));
		
		
//		boys.remove("Ajay");
		System.out.println(boys);
		students.removeAll(boys);
		System.out.println(students);
		
		
//		length   vs   length()   vs size()
		System.out.println(students.size());
		

	}

}
