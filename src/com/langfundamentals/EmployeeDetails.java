package com.langfundamentals;

public class EmployeeDetails {
    
	static String companyName = "Suntech Solutions";
	static String companyLocation = "Hi-Tech city";
	
	String employeeName;
	int employeeId;
	String designation;
	String department;
	int salary;
	String remoteLocation;
	
	static {
		System.out.println("  welcome to SunTech Solutions Employee HRMS portal\n  ");
	}
	
	void displayEmployeeDetails() {
		System.out.println("---- Employee Details-----\n");
		System.out.println("Employee Name :"+ employeeName);
		System.out.println("Employee Id :"+employeeId);
		System.out.println("Designation :"+designation);
		System.out.println("Department : "+department);
		System.out.println("Salary :"+salary);
		System.out.println("Remote Location :"+remoteLocation);
	}
	
	void promoteEmployee(String role) {
		designation = role;
	}
	
	void updateSalary() {
		salary = salary + 5000;
	}
	
	void updateEmployeeLocation(String location) {
		remoteLocation = location;
	}
	public static void main(String[] args) {
       EmployeeDetails e1 = new EmployeeDetails();
       
       e1.employeeName = "Vijay";
       e1.employeeId = 101;
       e1.designation = "Junior Developer";
       e1.department = "IT";
       e1.salary = 100000;
       e1.remoteLocation = "Ongole";
       e1.displayEmployeeDetails();
       e1.promoteEmployee("Senior Developer");
       e1.updateSalary();
       e1.updateEmployeeLocation("Tambaram");
       e1.displayEmployeeDetails();
       
       System.out.println("--------------------------------");
       
       EmployeeDetails e2 = new EmployeeDetails();
       e2.employeeName = "Ramu";
       e2.employeeId = 102;
       e2.designation = "Manual Testing";
       e2.department = "IT";
       e2.salary = 70000;
       e2.remoteLocation = "Hyderabad";
       e2.displayEmployeeDetails();
       e2.promoteEmployee("Automate Testing");
       e2.updateSalary();
       e2.updateEmployeeLocation("Noida");
       e2.displayEmployeeDetails();
       
       
	}

}
