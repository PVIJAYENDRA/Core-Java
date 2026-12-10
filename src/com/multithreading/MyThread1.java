package com.multithreading;

public class MyThread1 implements Runnable {

	public static void main(String[] args) {
		System.out.println("main method started ");
		
		MyThread1 m1 = new MyThread1();
		Thread t = new Thread(m1);
		t.start();// The method start() is undefined for the type MyThread1

		for (int i = 0; i <= 100; i++) {
			System.out.println("main");
		}

		System.out.println("main method ended ");

	}

	@Override
	public void run() {
		System.out.println("run method started");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 100; i++) {
			System.out.println("run  ");
		}
		System.out.println("run method ended");

	}
	
	public void run(int x) {
		System.out.println("run method started");
		System.out.println(Thread.currentThread());

		for (int i = 0; i <= 100; i++) {
			System.out.println("run  ");
		}
		System.out.println("run method ended");

	}

}
