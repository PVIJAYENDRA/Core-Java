package com.langfundamentals;

class Digitalwatch {

	String brandName;
	String watchType;
	int hours;
	int minutes;
	int seconds;
	double price;

	// Display time
	void displayTime() {
		System.out.println("Time: " + hours + ":" + minutes + ":" + seconds);
	}

	// Display all watch details
	void displaywatchDetails() {
		System.out.println("Brand Name : " + brandName);
		System.out.println("Watch Type : " + watchType);
		
		System.out.printf("Time       : %02d:%02d:%02d%n", hours, minutes, seconds);
		 
		System.out.println("Time       : " + hours + ":" + minutes + ":" + seconds);

		System.out.println("Price      : " + price);
	}

	// Increase hour by 1
	void updateHour() {
		hours++;

		if (hours == 24) {
			hours = 0;
		}

		System.out.println("After updating hour:");
		displayTime();
	}

	// Increase minutes by 5
	void updateMinutes() {
		minutes = minutes + 5;

		if (minutes >= 60) {
			minutes = minutes - 60;
			updateHour();
		} else {
			System.out.println("After updating minutes:");
			displayTime();
		}
	}

	public static void main(String[] args) {

		Digitalwatch watch1 = new Digitalwatch();
		watch1.brandName = "Casio";
		watch1.watchType = "Digital";
		watch1.hours = 10;
		watch1.minutes = 20;
		watch1.seconds = 30;
		watch1.price = 2500.00;

		System.out.println("----- Initial Time -----");
		watch1.displayTime();

		System.out.println("\n----- Watch Details -----");
		watch1.displaywatchDetails();

		System.out.println("\n----- Updating Hour -----");
		watch1.updateHour();

		System.out.println("\n----- Updating Minutes -----");
		watch1.updateMinutes();

		System.out.println("\n----- Updating Minutes Again -----");
		watch1.updateMinutes();
	}
}
