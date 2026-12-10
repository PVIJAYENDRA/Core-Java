package com.collections;

public class Laptop implements Comparable<Laptop>{
	String model;
	String name;
	double price;
	public Laptop(String model, String name, double price) {
		this.model = model;
		this.name = name;
		this.price = price;
	}
	

	@Override
	public String toString() {
		return "Laptop [model=" + model + ", name=" + name + ", price=" + price + "]";
	}
	
	@Override
	public int compareTo(Laptop o) {
		if(this.price < o.price) {
			return -1;
		}
		else if(this.price > o.price) {
			return 1;
		}
		else {
			return 0;
		}
		
		
		// Ascending Order sorted
//		return this.brand.compareTo(o.brand);
	
//		Descending Order sorted
//		return -this.brand.compareTo(o.brand);
		
	}
	
}
