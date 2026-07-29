package com.javaintro;

public class TestDemo3 {
    
    static void method1() {
    	 method2();
    	 System.out.println("method1 called");
     }
     
     static void method2() {
    	 TestDemo3 t = new TestDemo3();
    	 t.method3();
    	 System.out.println("method2 called");
     }
     
     void method3() {
    	 System.out.println("method3 called");
     }
     
     public static void main(String[] args) {
    	 System.out.println("main method started");
    	 method1();
    	 System.out.println("main method ended");
     }

}
