package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LaptopTestDemo {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<Integer>();

		list.add(10);
		list.add(50);
		list.add(70);
		list.add(20);
		list.add(40);
		list.add(30);

		Collections.sort(list);
		System.out.println(list);
		
		System.out.println("----------------------------");
		Laptop l1 = new Laptop("Intel Graphics", "HP", 97000.00);
		Laptop l2 = new Laptop("Ryzen", "Lenevo", 43000.00);
		Laptop l3 = new Laptop("VivoBook", "ASUS", 38000.00);
		Laptop l4 = new Laptop("Pavilon", "HP", 75000.00);
		Laptop l5 = new Laptop("Macbook", "Mac", 130000.00);

		List<Laptop> laptopList = new ArrayList<>();

		laptopList.add(l1);
		laptopList.add(l2);
		laptopList.add(l3);
		laptopList.add(l4);
		laptopList.add(l5);
		
		Collections.sort(laptopList);
		
		for(Laptop l : laptopList) {
			System.out.println(l);
		}

//		System.out.println(laptopList);

	}

}
