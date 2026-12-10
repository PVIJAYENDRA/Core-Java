package com.multithreading;

class BookMyShow {
	int total_tickets = 10;

	 synchronized void  bookMyTickets(String customerName, int tickets) {
		if (tickets <= total_tickets) {

			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			total_tickets = total_tickets - tickets;
			System.out.println("Your tickets has booked successfully Mr/Ms: " + customerName);
			System.out.println("Your total tickets booked are " + tickets);
			System.out.println("Available tickets are " + total_tickets);
		} else {
			System.err.println("Tickets have been sold out");
			System.err.println("Available tickets are " + total_tickets);
		}
	}

}

class Customer extends Thread {
	BookMyShow bms;
	String name;
	int tickets;

	public Customer(BookMyShow bms, String name, int tickets) {
		this.bms = bms;
		this.name = name;
		this.tickets = tickets;
	}

	@Override
	public void run() {
		bms.bookMyTickets(name, tickets);
	}
}

public class TestBookMyShowDemo {

	public static void main(String[] args) {
		BookMyShow bms = new BookMyShow();
		Customer c1 = new Customer(bms, "AAA", 6);
		c1.start();

		Customer c2 = new Customer(bms, "BBB", 7);
		c2.start();

	}

}
