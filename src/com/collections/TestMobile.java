package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		Mobile m1 = new Mobile("T1 Pro", "Vivo", 25000.00);
		Mobile m2 = new Mobile("18 Pro Max", "Iphone", 250000.00);
		Mobile m3 = new Mobile("S26", "Samsung", 179000.00);
		Mobile m4 = new Mobile("T6 Pro", "Vivo", 35000.00);
		Mobile m5 = new Mobile("Edge 50", "Motorala", 45000.00);

		List<Mobile> mobileList = new ArrayList<>();
		mobileList.add(m1);
		mobileList.add(m2);
		mobileList.add(m3);
		mobileList.add(m4);
		mobileList.add(m5);

		// Lambda Expression 
		Comparator<Mobile> comp = (o1, o2) -> {
			if (o1.price < o2.price) {
				return -1;
			} else if (o1.price > o2.price) {
				return 1;
			} else {
				return 0;
			}
		};

//		Anonymous Inner class implements Comparator
		Comparator<Mobile> c = new Comparator<Mobile>() {

			@Override
			public int compare(Mobile o1, Mobile o2) {
				if (o1.price < o2.price) {
					return -1;
				} else if (o1.price > o2.price) {
					return 1;
				} else {
					return 0;
				}

				// return o1.brand.compareTo(o2.brand) -> Alphabetical order
			}
		};

		Collections.sort(mobileList, c);

//		Lambda expression
//		mobileList.sort((o1, o2) -> Double.compare(o1.price, o2.price));

		for (Mobile m : mobileList) {
			System.out.println(m);
		}

	}

}
