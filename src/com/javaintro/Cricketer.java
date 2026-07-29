package com.javaintro;

public class Cricketer {
    int age;
    String name;
	public static void main(String[] args) {
        System.out.println("main method called");
        Cricketer c = new Cricketer(20, "Vijay");
        System.out.println(c.age);
        System.out.println(c.name);
	}
	Cricketer(int age , String name){
		this.age = age ;
		this.name = name;
	}

}
