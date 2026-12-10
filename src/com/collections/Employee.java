package com.collections;

public class Employee {
	int eid;
	String ename;
	double esal;
	int age;
	
	@Override
	public String toString() {
		return "[Employee id : " + eid + ", Employee name : " 
				+ ename + ", Employee esal : " + esal + ", Employee age : " + age + "] ";
	}
	public Employee(int eid, String ename, double esal, int age) {
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		this.age = age;
	}
	
	
	
}
