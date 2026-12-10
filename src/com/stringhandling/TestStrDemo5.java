package com.stringhandling;

public class TestStrDemo5 {

	public static void main(String[] args) {
		String[] names = {"Virat", "Rohit", "Abhishek", "Jadeja"};
		
		for(String name: names) {
			if(name.contains("hi") ) {
				System.out.println(name);
			}
		}
		
	}

}
