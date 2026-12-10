package com.oopss;

public class TestStudent {

	public static void main(String[] args) {
		Student s1 = new Student(27, "Vijayendra", 22);
		System.out.println(s1.id());
		System.out.println(s1.name());
		System.out.println(s1.age());
	}

}
