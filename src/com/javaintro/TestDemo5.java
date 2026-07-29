package com.javaintro;

public class TestDemo5 {
	
	
	
	{
		System.out.println("Instance Block Called");
		method1();
		method2();
		method3();
		method4();
	}
	
	static {
		new TestDemo5();
	}
	
	public void method1() {
		System.out.println("method1 called");
	}
	
	public void method2() {
		System.out.println("method2 called");
	}
	
	public void method3() {
		System.out.println("method3 called");
	}
	
	public void method4() {
		System.out.println("method4 called");
	}
	
	public static void main(String[] args) {
		
	}
	
    

}
