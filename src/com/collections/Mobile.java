package com.collections;

public class Mobile {
	String model;
	String name;
	double price;

	public Mobile(String model, String name, double price) {
		this.model = model;
		this.name = name;
		this.price = price;
	}

	@Override
	public String toString() {
		return "Mobile [model=" + model + ", name=" + name + ", price=" + price + "]";
	}

}
