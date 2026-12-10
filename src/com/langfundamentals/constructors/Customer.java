package com.langfundamentals.constructors;


class Person {

	int id;
	String name;

	public Person() {
		System.out.println("Hello Karthik");
	}

	public Person(int id, String name) {
		this.id = id;
		this.name = name;
	}

}

class Customer extends Person {

	int age;
	String name;

	public Customer() {
		this(10,"unknown");
		System.out.println("hello no args");
	}

	public Customer(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	public static void main(String[] args) {
		Customer c = new Customer();
	}
}
