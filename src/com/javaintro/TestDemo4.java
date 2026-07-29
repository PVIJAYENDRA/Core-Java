package com.javaintro;

public class TestDemo4 {
	
	
	
	//Static Block  
	//Instance Blocks
	//Constructors
	
	// Note : For every object creation loads all the instance blocks before constructor executed

	
	TestDemo4(){
		System.out.println("Constructor called");
	}
    
	static {
		System.out.println("static block called");
	}
	
	{
		System.out.println("Instance Block1 Called");
	}
	
	
	TestDemo4(int a){
		System.out.println("Parameterzed Constructor");
	}
	
	{
		System.out.println("Instance Block2 Called");
	}
	
	
	
	public static void main(String[] args) {
        new TestDemo4(10);
        new TestDemo4();
	}
	
	//Static Block  
	//Instance Blocks
	//Constructors
	
	// Note : For every object creation loads all the instance blocks before constructor executed

}
