package com.langfundamentals;


import java.math.BigDecimal;
import java.math.BigInteger;

public class TestDataTypesDemo2 {
	 //BigInteger
	 BigInteger bi1 = new BigInteger("1020202074738798389438");
	 BigInteger bi2 = new BigInteger("456789794879342709346002");
	 
	 //BigDecimal
	 BigDecimal bd1 = new BigDecimal("89876518209009634633");
	 BigDecimal bd2 = new BigDecimal(2147483647);
     BigDecimal bd3 = new BigDecimal(3456879469675364L);
     BigDecimal bd4 = new BigDecimal(4575423.9665976);
     
     
  // Wrapper Objects
     Byte b = 127;
     Short s = 14555;
     Integer i = 456768767;
     
     int a = 20;
     Integer obj1 = a; // Autoboxing: int converted to Integer automatically
     
     Integer obj2 = new Integer(50);
     int num = obj2; // Auto-unboxing: Integer converted to int automatically
     
     Long l = 897657867L;
     
     Float f = 7564578.97656F;
     Double d = 896574509876.9787653267;
     
     Character c = 'B';
     Boolean boo = false;
     
     int i1 = new Integer(121);
     
    
     
	public static void main(String[] args) {
       
        TestDataTypesDemo2 t1 = new TestDataTypesDemo2();
        
        // BigIntegers
       
        //public BigInteger add(BigInteger val)
        System.out.println("Addition of BigInteger : " + t1.bi1.add(t1.bi2));
        
       // public BigInteger subtract(BigInteger val)
        System.out.println("Subtracting Two BigInteger : "+ t1.bi2.subtract(t1.bi1));
        
        //public BigInteger multiply(BigInteger val)
        System.out.println("Multiplying of BigInteger : "+ t1.bi1.multiply(t1.bi2));
        
        // public BigInteger remainder(BigInteger val)
        System.out.println("Remainder of BigInteger : "+ t1.bi2.remainder(t1.bi1));
        
        // public BigInteger pow(int exponent)
        System.out.println("Power of BigIntegers : "+ t1.bi1.pow(3));
        
        System.out.println("--------------------------------------------------------------");
        //BigDecimal
        
        //public BigDecimal add(BigDecimal val)
        System.out.println("Addition of BigDecimal : " + t1.bd1.add(t1.bd2));
        
       // public BigDecimal subtract(BigDecimal val)
        System.out.println("Subtracting Two BigInteger : "+ t1.bd1.subtract(t1.bd2));
        
        //public BigDecimal multiply(BigDecimal val)
        System.out.println("Multiplying of BigInteger : "+ t1.bd3.multiply(t1.bd2));
        
        // public BigDecimalremainder(BigDecimal val)
        System.out.println("Remainder of BigInteger : "+ t1.bd3.remainder(t1.bd2));
        
        // public BigDecimal pow(int exponent)
        System.out.println("Power of BigIntegers : "+ t1.bd2.pow(16));
        
        
        System.out.println(t1.obj1);
        System.out.println(t1.num);
        
        
        
        
        
        
	}

}
