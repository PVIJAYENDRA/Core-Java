package com.langfundamentals;

public class TypesOfMethodsDemoTask1 {
    static String storeName = "Vishal Mart";
    String customerName;
    String productName;
    double price;
    int quantity;
    double totalPrice = 0.0;

    void addproduct(String pname, double pr, int qty) {
    	productName = pname;
    	price = pr;
    	quantity = qty;
    	System.out.println("Product Added to cart Successfully");
    }
    
    void calculateTotal(double discount) {
    	System.out.println("------------------------------------------");
    	totalPrice = ((100 - discount)  * (quantity * price)) / 100;
    	System.out.println("Total Price : "+totalPrice);
    	System.out.println("------------------------------------------");

    }
    
    void displaycart() {
    	System.out.println("----------------------------------------------");
    	System.out.println("----Cart Details-----");
    	System.out.println();
    	System.out.println("Store Name : " + storeName);
    	System.out.println("Customer Name : "+ customerName);
    	System.out.println("Product Name : "+ productName);
    	System.out.println("Price : " + price);
    	System.out.println("Quantity : "+quantity);
    }
	public static void main(String[] args) {
		TypesOfMethodsDemoTask1 t1 = new TypesOfMethodsDemoTask1();
		t1.customerName = "Vijay";
		t1.addproduct("Water Bottle", 150, 2);		
		t1.displaycart();
		t1.calculateTotal(5);
		
		System.out.println();
		TypesOfMethodsDemoTask1 t2 = new TypesOfMethodsDemoTask1();
		t1.customerName = "Sandeep";
		t1.addproduct("Bag", 600, 1);
		
		t1.displaycart();
		t1.calculateTotal(7);
      
	}

}
