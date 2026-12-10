package com.langfundamentals.constructors;

import java.util.Scanner;

class Product {

	String model;
	String brand;
	double price;

	public Product() {
		System.out.println("no arg constructor called from Product!!");
	}

	public Product(String model, String brand, double price) {
		System.out.println("parameterized constructor called from Product !");
		this.model = model;
		this.brand = brand;
		this.price = price;
	}

	void productInfo() {
		System.out.println("Model of The Product : " + model);
		System.out.println("Brand of The Product : " + brand);
		System.out.println("Price of The Product : " + price);
		System.out.println("****************************************");
	}

}

public class Mobile extends Product {

	public Mobile() {
		System.out.println("no arg constructor called from Mobile!!");
	}

	Mobile(String model, String brand, double price) {
		super(model, brand, price);
		System.out.println("parameterized constructor called from Mobile !");
	}

	public static void main(String[] args) {
		System.out.println("main method started from Mobile ");
		Scanner sc = new Scanner(System.in);

		Mobile m = new Mobile();	
		m.productInfo();

		Mobile m1 = new Mobile("9R", "One Plus", 40000.00);
		m1.productInfo();

		System.out.println("main method ended from Mobile ");
		
		sc.close();

	}

}