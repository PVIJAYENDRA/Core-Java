package com.multithreading;

public class TestPriorityDemo extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started");
		TestPriorityDemo t = new TestPriorityDemo();
		t.start();
		Thread.currentThread().setPriority(MIN_PRIORITY);
//		Thread.currentThread().setPriority(100);
		for(int i = 0 ; i < 10; i++) {
			System.out.println("main : "+ i);
		}
		
		System.out.println("main method ended");
		
		
		
		
	}
	
	@Override
	public void run() {
		System.out.println("run method started");
		Thread.currentThread().setPriority(MAX_PRIORITY);
		for(int i = 0 ; i < 10; i++) {
			System.out.println("run : "+ i);
		}
		System.out.println("run method ended");
	}

}
