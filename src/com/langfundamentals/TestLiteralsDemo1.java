package com.langfundamentals;


// Note : Generally, Java is a case-sensitive programming language but not for the Literals
public class TestLiteralsDemo1 {

	public static void main(String[] args) {
//      The Below 3 variables are Decimal Literals
//	    Decimal means which base is 10 -> 0 to 9
		
		int a1 = 10;
		int a2 = 124;
		int a3 = 678;
		System.out.println("----------------------------------------");
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		
		
//      The Below values are Octal Literals 
//		Octal means which the base is 8 -> 0 to 7
//		Octal Literal starts with 0.
		
		int a4 = 0123; // 0 + (1 x 8^2) + (2 x 8^1) + (3 x 8^0) = 64 + 16 + 3 => 83 
		int a5 = 0674; // 0 + (6 x 8^2) + (7 x 8^1) + (4 x 8^0) = 384 + 56 + 4 => 444
//		int a6 = 0876; // CE : The literal 0876 of type int is out of range 
		
		System.out.println("----------------------------------------");
		System.out.println(a4);
		System.out.println(a5);
		
		
		
//      The Below values are Hexa-Decimal Literals
//		Hexa-decimal means which base is 16 -> 0 to 9 and a-f/A-F a=10, b=11, c=12, d=13, e=14, f=15
//      Hexadecimal Literals starts with 0x or 0X 
		
//		1*16^2 + 2*16^1 + 3*16^0 = 256 + 32 + 3 = 291
	    int a7 = 0x123;
	    int a8 = 0xabc;// 2765
	    int a9 = 0x1a2b;// 6699
	    int a10 = 0xbee;// 3054
	    
	    System.out.println("----------------------------------------");
	    System.out.println(a7);
	    System.out.println(a8);
	    System.out.println(a9);
	    System.out.println(a10);
	    
	    
// 		The Below values are Binary Literals
//		Binary means which base is 2 -> 0 & 1
//	    Binary Literals starts with 0b or 0B
	    
	    int a11 = 0b1001;
	    int a12 = 0b1010;
	    int a13 = 0b111;
	    
	    System.out.println("--------------------------------------------");
	    System.out.println(a11);
	    System.out.println(a12);
	    System.out.println(a13);
		
		
	}

}
