package com.langfundamentals.constructors;

public class Laptop {
	String model;
	String brand;
	double price;

	public Laptop() {
		System.out.println("no arg constructor called !");
	}

//	Copy Constructor 
	public Laptop(Laptop l) {
		System.out.println("Paramaeterized constructor ");
		this.model = l.model;
		this.brand = l.brand;
		this.price = l.price;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

		Laptop l1 = new Laptop();
		l1.model = "Intel Graphics";
		l1.brand = "Dell";
		l1.price = 100000.00;
		l1.show();

		Laptop l2 = new Laptop(l1);
		l2.show();

	}

	void show() {
		System.out.println("***************");
		System.out.println(model);
		System.out.println(brand);
		System.out.println(price);
		System.out.println("***************");

	}

}