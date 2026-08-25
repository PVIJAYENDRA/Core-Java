package com.langfundamentals;

public class Courier_Deliveries {
    String customerName;
    int courierId;
    String source;
    String destination;
    double weight;
    double deliveryAmount;
    
    static int totalcouriers;
    static double totalweight;
    static double  totalAmountCollected;
    static double priceperkg = 100.0;
    
    static{
 	   System.out.println("Welcome to Quickship Courier!");
    }
    
    void bookcourier(){
       deliveryAmount = weight * priceperkg;
 	   totalcouriers++;
 	   totalweight += weight;
 	   System.out.println("Total Weight : "+weight);
 	   totalAmountCollected += deliveryAmount;
 	   System.out.println("TotalAmountCollected : " + deliveryAmount);
 	  System.out.println("Booking successful for Courier ID: " + courierId + " | Amount: " + deliveryAmount);
 	   
    }
    
    void  displayCourierDetails() {
    	System.out.println("--- Courier Details ---");
    	System.out.println("Customer Name : "+ customerName);
    	System.out.println("Courier Id : "+ courierId);
    	System.out.println("Source : "+ source);
    	System.out.println("Destination : "+ destination);
    	System.out.println("Weight : "+ weight);
    	System.out.println("Delivery Amount : "+ deliveryAmount);
    	
    }
    
    static void displayTodayscollection() {
    	  System.out.println("=== Today's Collection Summary ===");
    	System.out.println("Toatl Couriers Booked: "+ totalcouriers);
    	System.out.println("Total Weight          : " + totalweight + " kg");
    	System.out.println("TotalAmountCollected : "+ totalAmountCollected);
    }
    
	public static void main(String[] args) {

       Courier_Deliveries c1 = new Courier_Deliveries();
       c1.customerName = "Ram Prasad";
       c1.courierId = 123451;
       c1.source = "Hyderabad";
       c1.destination = "Vijayawada";
       c1.weight = 70.0;
       
       c1.bookcourier();
       c1.displayCourierDetails();

       System.out.println();
       
       
       Courier_Deliveries c2 = new Courier_Deliveries();
       c2.customerName = "Anitha";
       c2.courierId = 123452;
       c2.source = "Chennai";
       c2.destination = "Delhi";
       c2.weight = 20.0;
       
       c2.bookcourier();
       c2.displayCourierDetails();

       System.out.println();
       displayTodayscollection();
	}

}
