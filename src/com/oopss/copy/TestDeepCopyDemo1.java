package com.oopss.copy;

class Employee{
	int eid;
	String ename;
	double salary;
	Address1 address1;
	
	public Employee(int eid, String ename, double salary, Address1 address1) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
		this.address1 = address1;
	}
	
	public Employee(Employee emp) {
		this.eid = emp.eid;
		this.ename = emp.ename;
		this.salary = emp.salary;
		this.address1 = new Address1(emp.address1);
		
	}
	
	
}
class Address1{
	String city;

	public Address1(String city) {
		super();
		this.city = city;
	}

	public Address1(Address1 address1) {
		this.city = address1.city;
	}
	
	
	
}
public class TestDeepCopyDemo1 {

	public static void main(String[] args) {
		Address1 address1 = new Address1("Hyderabad");
		Employee emp1 = new Employee(1,"Vijay" , 50000.00, address1);
		System.out.println(emp1.eid);
		System.out.println(emp1.ename);
		System.out.println(emp1.salary);
		System.out.println(emp1.address1.city);
		System.out.println("--------------------------------");
		
		Employee emp2 = new Employee(emp1);
		System.out.println(emp2.eid);
		System.out.println(emp2.ename);
		System.out.println(emp2.salary);
		System.out.println(emp2.address1.city);
		System.out.println("--------------------------------");
		
		emp2.address1.city = "Banglore";
		System.out.println(emp2.address1.city);
		System.out.println("--------------------------------");
		System.out.println(emp1.address1.city);

	}

}
