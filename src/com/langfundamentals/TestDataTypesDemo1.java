package com.langfundamentals;

public class TestDataTypesDemo1 {
    
    byte b; //0
    short s;//0
    int i;//0
    long l;//0
    
    float f;//0.0
    double d;//0.0
    
    char c ; //(empty space)
    boolean boo; //false
	public static void main(String[] args) {
		TestDataTypesDemo1 t = new TestDataTypesDemo1();
		System.out.println("Byte value : " + t.b);
		System.out.println("Short Value : " + t.s);
		System.out.println("Integer Value : " + t.i);
		System.out.println("Long Value : " + t.l);
		
		System.out.println("Float Value : " + t.f);
		System.out.println("Double Value : "+t.d);
		
		System.out.println("Char Value : "+t.c);
		System.out.println("Boolean Value : "+t.boo);
		
		// Widening and narrowing are the two types of primitive typecasting in Java
				// Implicit Conversion or Widening ->  
				    // Converting a smaller primitive type to a larger primitive type.
				    // The Direction: byte → short → char → int → long → float → double
				
				//Narrowing Conversion (Explicit) ->
				     // Converting a larger primitive type to a smaller primitive type
				     // The Direction: double → float → long → int → char → short → byte

	}

}
