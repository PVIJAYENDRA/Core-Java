package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestEmployee {

	public static void main(String[] args) {
		Employee emp1 = new Employee(7, "Dhoni", 7700000.00, 42);
		Employee emp2 = new Employee(18, "Virat", 5000000.00, 37);
		Employee emp3 = new Employee(1, "KL Rahul", 2700000.00, 35);
		Employee emp4 = new Employee(45, "Rohit", 4500000.00, 38);
		
		List<Employee> empList = new ArrayList<>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		
		System.out.println(empList);
		
		// By using For Each loop
		
		for(Employee emp : empList) {
			System.out.println(emp);
		}
		System.out.println("**********************************************************************");
//		by using iterator() method
		Iterator<Employee> itr = empList.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println("************************************************************");
		
//		By using listIterator() method
		ListIterator<Employee> litr = empList.listIterator();
		while(litr.hasNext()) {
			litr.next();
		}
		
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
	}

}
