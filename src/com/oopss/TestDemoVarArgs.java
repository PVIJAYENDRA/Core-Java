package com.oopss;

public class TestDemoVarArgs {

	void main(String[] args) {
		
		addition();
		
		addition(10);
		
		addition(10, 20);
		
		addition(10, 20, 30);
		
		addition(10, 20, 30, 40);
		
		addition(10, 20, 30, 40, 50);

	}
	
	// no arg method
	void addition() {
		System.out.println("addition method no arg called");
	}
	
//	one arg method 
	void addition(int a) {
	   System.out.println("addition method one arg called : " + (a));
	}
	
	
	void addition(int... number) {
		
		int sum = 0;
		for(int num : number) {
			sum += num;
		}
		System.out.println("addition method arg called : " + sum);
	}

}
