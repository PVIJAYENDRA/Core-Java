package com.langfundamentals;

import java.util.Scanner;

public class Pizza_Bill_Calculation {
	
	 static final int  S = 70;
	 static final int  M = 100;
	 static final int  L = 150;
	 
	 static {
		 System.out.println("Welcome to Pizza World");
	 }
	 
	 double getPizzaPrice(char size) {
		 if(size == 'S') {
			 return S;
		 }
		 else if( size == 'M') {
			 return M;
		 }
		 else if(size == 'L') {
			 return L;
		 }
		 else {
			 return -1;
		 }
		 
	 }
	 
	 double calculatepizzacost(double price , int quantity){
		 return price * quantity;
	 }
	 
	 double calculateDeliveryCharge(double distance) {
		 double fare = 0.0;
		 if( distance >= 0 && distance <= 10) {
			  fare = 70;
		 }
		 else if(distance > 10 && distance <= 20){
			fare =  100;
		 }
		 else if(distance > 20) {
			 fare =  150;
		 }
		 return fare;
	 }
	 
	 double calculateFinalBill(double pizzacost, double deliveryCharge) {
		 return pizzacost + deliveryCharge;
	 }
	 
	 
	 void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Pizza size ( S/M/L) : ");
		char pizzaSize = sc.next().charAt(0);
		
		
		System.out.print("Enter quantity required : ");
		int quantity = sc.nextInt();
		
		System.out.print("Enter the distance : ");
		double distance = sc.nextDouble();
		
		double pizaPrice = getPizzaPrice(pizzaSize);
		double pizzacost = calculatepizzacost(pizaPrice, quantity);
		double deliveryCharge = calculateDeliveryCharge(distance);
		double finalBill = calculateFinalBill(pizzacost, deliveryCharge);
		
		
		System.out.println("----------------------------Bill Summary--------------------------------");
		System.out.println("Pizza Size : "+ pizzaSize);
		System.out.println("Price Cost  : " + pizzacost);
		System.out.println("Delivery Charge : " + deliveryCharge);
		System.out.println("Final Binal : " + finalBill);
		
		
		sc.close();
		
		
	}

}
