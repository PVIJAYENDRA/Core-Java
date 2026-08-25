package com.langfundamentals;

public class EmloyeeSalary {
    
	String EmployeeName ;
	int Monthly_Salary;
	int Monthly_GST;
	int Monthly_PF;
	int Net_Monthly_Salary;
	int Annual_GST;
	int Annual_PF;
	int Annual_Net_Salary;
	
	
	
	void calculateMonthlyGST() {
		Monthly_GST = (3 * Monthly_Salary )/100;
	}
	
	void calculateMonthlyPF() {
		Monthly_PF = ( 2 * Monthly_Salary)/100;
	}
	
	void calculateNetMonthlysalary() {
		Net_Monthly_Salary = Monthly_Salary - Monthly_GST - Monthly_PF;
	}
	
	
	void calculateAnnualGST() {
		Annual_GST = Monthly_GST * 12;
	}
	
	void calculateAnnualPF() {
		Annual_PF = Monthly_PF * 12;
	}
	
	void calculateAnnualNetSalary() {
		Annual_Net_Salary = Net_Monthly_Salary * 12;
	}
	
	void displayEmployeeDetails() {
		System.out.println("Employee Name : " + EmployeeName);
		System.out.println("Monthly Salary : "+ Monthly_Salary);
		System.out.println("Monthly GST : "+ Monthly_GST);
		System.out.println("Montly PF : "+ Monthly_PF);
		System.out.println("Net Monthly Salary : " + Net_Monthly_Salary);
		System.out.println("Annual GST : "+ Annual_GST);
		System.out.println("Annual PF : "+ Annual_PF);
		System.out.println("Annual Net Salary : "+ Annual_Net_Salary);
	}
	public static void main(String[] args) {
		EmloyeeSalary e = new EmloyeeSalary();
		e.EmployeeName = "Vijay";
		e.Monthly_Salary = 50000;
		
	    e.calculateMonthlyGST();
	    e.calculateMonthlyPF();
	    e.calculateNetMonthlysalary();
	    e.calculateAnnualGST();
	    e.calculateAnnualPF();
	    e.calculateAnnualNetSalary();
	    e.displayEmployeeDetails();
	    
	    
	   System.out.println("----------------------------------------------------------");
	    
	    
	    EmloyeeSalary f = new EmloyeeSalary();
	    f.EmployeeName = "Ravi";
		f.Monthly_Salary = 30000;
		
		
	    f.calculateMonthlyGST();
	    f.calculateMonthlyPF();
	    f.calculateNetMonthlysalary();
	    f.calculateAnnualGST();
	    f.calculateAnnualPF();
	    f.calculateAnnualNetSalary();
	    f.displayEmployeeDetails();
		
		
	}

}
