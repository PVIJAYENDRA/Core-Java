package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestListDemo6 {

	public static void main(String[] args) {
		
//		java.lang.UnsupportedOperationException
		List list = Arrays.asList(10, 20, 30, 40, 50);

		System.out.println(list);
		list.add(60);
		System.out.println(list);
	}

}
