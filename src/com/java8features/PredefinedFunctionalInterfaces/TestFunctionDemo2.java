package com.java8features.PredefinedFunctionalInterfaces;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Student {
	String name;
	int marks;

	public Student(String name, int marks) {
		this.marks = marks;
		this.name = name;
	}

}

public class TestFunctionDemo2 {

	public static void main(String[] args) {
		Predicate<Student> p1 = (st) -> st.marks > 80;

		Function<Student, String> f1 = (st) -> {
			String grade = "";

			if (st.marks > 90 && st.marks <= 100) {
				grade = "A";
			} else if (st.marks > 80 && st.marks <= 90) {
				grade = "B";
			} else if (st.marks > 70 && st.marks <= 80) {
				grade = "C";
			} else if (st.marks > 60 && st.marks <= 70) {
				grade = "D";
			} else if (st.marks > 50 && st.marks <= 60) {
				grade = "E";
			} else {
				grade = "F";
			}

			return grade;
		};

		Consumer<Student> c1 = (st) -> {
			System.out.println("Name of the student : " + st.name);
			System.out.println("Marks of the student : " + st.marks);
			System.out.println("Grade of the student : " + f1.apply(st));
			System.out.println("------------------------------");

		};

		Student[] students = { new Student("Gill", 98), new Student("Rohit", 85), new Student("Kohli", 77),
				new Student("Gaikwad", 67), new Student("Rahane", 39) };

		for (Student s : students) {

			if (p1.test(s)) {
				c1.accept(s);
			}

		}

	}

}
