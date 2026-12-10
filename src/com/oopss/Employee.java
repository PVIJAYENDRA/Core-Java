package com.oopss;

// DTO : Data Transfer Object
// POJO : Plain Object Java Object
public class Employee {
	private int eid;
	private String ename;
	private double esal;

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", esal=" + esal + "]";
	}

	// no arg constructor
	public Employee() {

	}

	// parameterized constructor
	public Employee(int eid, String ename, double esal) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
	}

	// setters & getters
	public void setEid(int eid) {
		this.eid = eid;
	}

	public int getEid() {
		return eid;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public String getEname() {
		return ename;
	}

	public void setEsal(double esal) {
		this.esal = esal;
	}

	public double getEsal() {
		return esal;
	}
}
