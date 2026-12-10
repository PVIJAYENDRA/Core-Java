package com.java8features.streams;

import java.util.Arrays;
import java.util.List;

class Employee{
	int sid;
	String name;
	double salary;
	public Employee(int sid, String name, double salary) {
		this.sid = sid;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [sid=" + sid + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
}
public class TestStreamDemo5 {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
				
				new Employee(101, "Abhi", 56000.00),
				new Employee(102, "Bhanu", 69000.00),
				new Employee(103, "Charan", 34000.00)
	    );
		
		employees.stream().filter(emp -> emp.salary > 50000).forEach(System.out::println);
	}

}
