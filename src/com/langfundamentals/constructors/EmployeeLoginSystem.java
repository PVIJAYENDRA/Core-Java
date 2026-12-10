package com.langfundamentals.constructors;

public class EmployeeLoginSystem {
     
	public EmployeeLoginSystem(String employeeName, double salary, boolean doorpower, boolean blocked) {
		super();
		this.employeeName = employeeName;
		this.salary = salary;
		this.doorpower = doorpower;
		this.blocked = blocked;
	}

	String employeeName;
	double salary;
	boolean doorpower;
	boolean blocked;
	
	boolean checkAccess() {
		if(doorpower && !blocked) {
		    return true;	
		}
		return false;
	}
	

	
	void employeeDetails() {
		System.out.println("Employee Name : "+employeeName);
		System.out.println("Salary : "+ salary);
		System.out.println("Door Power : "+doorpower);
		System.out.println("Blocked Status : "+blocked);
	}
	public static void main(String[] args) {
       EmployeeLoginSystem e1 = new EmployeeLoginSystem("Vijay", 50000, true, false);
       System.out.println("Ckecking Access : " + e1.checkAccess());
       e1.employeeDetails();
	}

}
