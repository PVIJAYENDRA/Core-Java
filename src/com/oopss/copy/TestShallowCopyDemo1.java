package com.oopss.copy;


class Student implements Cloneable{
	int id;
	String name;
	Address address;
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	public Student(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	public Student(Student s1) {
		this.id = s1.id;
		this.name = s1.name;
		this.address = new Address(s1.address.city);
	}
}

class Address{
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}
	
	
	
}

public class TestShallowCopyDemo1 {

	public static void main(String[] args) throws CloneNotSupportedException{
		Address add = new Address("Ongole");
		Student s1 = new Student(1, "Vijay", add);
		
		System.out.println(s1.id); //1
		System.out.println(s1.name);// Vijay
		System.out.println(s1.address.city);// Ongole
		System.out.println("---------------------------------");
		
		// By using clone() method from object class
		Student s2 = (Student) s1.clone();
		System.out.println(s2.id); //1
		System.out.println(s2.name);// Vijay
		System.out.println(s2.address.city);// Ongole
		System.out.println("***********************************");
		
		s2.id = 2;
		s2.name = "Pathipati";
		s2.address.city = "Banglore";
		System.out.println(s2.id); //2
		System.out.println(s2.name);// Pathipati
		System.out.println(s2.address.city);// Banglore
		System.out.println("*************************************");
		
		
		System.out.println(s1.id); // 1
		System.out.println(s1.name);// Vijay
		System.out.println(s1.address.city);// Banglore
		
		
		
		
		
		

		
	}

}
