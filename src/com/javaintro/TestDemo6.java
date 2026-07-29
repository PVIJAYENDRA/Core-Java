package com.javaintro;

public class TestDemo6 {
    
	
	static int noOfObjects = 0;
	
	
	{
		noOfObjects = noOfObjects + 1;
	}
	
	public static void main(String[] args) {
		
       TestDemo6 t1 = new TestDemo6();
       TestDemo6 t2 = new TestDemo6();
       TestDemo6 t3 = new TestDemo6();
       System.out.println(noOfObjects);
	}

}
