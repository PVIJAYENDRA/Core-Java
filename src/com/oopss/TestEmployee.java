package com.oopss;

public class TestEmployee {
	
	public static void main(String[] args) {
		
		Employee emp3 = new Employee(7, "Dhoni", 500000.00);
		System.out.println(emp3);
		System.out.println(emp3.getEid());
		System.out.println(emp3.getEname());
		System.out.println(emp3.getEsal());
		
		Employee emp1 = new Employee();
		emp1.setEid(72);
		emp1.setEname("Tilak Varma");
		emp1.setEsal(100000.00);
	
		System.out.println(emp1.getEid());
		System.out.println(emp1.getEname());
		System.out.println(emp1.getEsal());
		
		
		Employee emp2 = new Employee();
		
		emp2.setEid(18);
		emp2.setEname("Kohli");
		emp2.setEsal(200000.00);
	
		System.out.println(emp2.getEid());
		System.out.println(emp2.getEname());
		System.out.println(emp2.getEsal());
		
		
		
	}

}
