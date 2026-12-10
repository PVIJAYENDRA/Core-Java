package com.oopss;

// Note : If the Object and sub-type there means first execute the match type executed if not have execute Object 
public class TestDemoOverloadingObj {

	void main(String[] args) {

// 		It calls the display(Integer i)
		display(100);


//		The method display(Object) is ambiguous for the type TestDemoOverloadingObj		
//      Integer or String for both Object data by default value is null. so, compiler confuses to which method need to call method.		
//		display(null);

	}

	
	void display(Object b) {
		System.out.println("Object argument passed");
	}

	void display(Integer i) {
		System.out.println("Integer argument passed");
	}

	void display(String s) {
		System.out.println("String argument passed");
	}

}
