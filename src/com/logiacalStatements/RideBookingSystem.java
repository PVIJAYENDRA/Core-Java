package com.logiacalStatements;

import java.util.Scanner;
import java.util.Arrays;
import java.util.List;

class RideBookingSystem {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("--- Welcome to the Taxi Ride Booking Simulator ---");

		// 1. Check Service Availability
		System.out.print("Enter city / area: ");
		String city = scanner.nextLine().trim().toLowerCase();

		List<String> serviceableAreas = Arrays.asList("downtown", "uptown", "suburb", "city center", "hyderabad");

		if (serviceableAreas.contains(city)) {
			System.out.println("Location verified. Service is available.");

			// 2. Driver Availability Check
			System.out.print("Enter number of available drivers nearby: ");
			int drivers = scanner.nextInt();

			if (drivers > 0) {
				System.out.println("Drivers are available. Proceeding to booking...");

				// 3. Distance-Based Ride Eligibility
				System.out.print("Enter your ride distance in KM: ");
				double distance = scanner.nextDouble();
				scanner.nextLine(); // Consume newline left-over

				if (distance < 2) {
					System.out.println("Booking Failed: Minimum distance not met (Must be at least 2 KM).");
				} else if (distance > 50) {
					System.out.println("Booking Failed: Outstation ride not supported.");
				} else {
					System.out.println("Distance eligibility verified.");

					// 9. Vehicle Type Selection (Processed early to determine rates)
					System.out.print("\nAvailable Vehicles: Bike, Auto, Car\nSelect vehicle type: ");
					String vehicle = scanner.nextLine().trim().toLowerCase();

					double baseMultiplier = 0.0;
					boolean validVehicle = true;

					if (vehicle.equals("bike")) {
						baseMultiplier = 0.8;
					} else if (vehicle.equals("auto")) {
						baseMultiplier = 1.0;
					} else if (vehicle.equals("car")) {
						baseMultiplier = 1.5;
					} else {
						validVehicle = false;
						System.out.println("Error: Invalid vehicle type selected.");
					}

					if (validVehicle) {
						// 4. Fare Calculation (Basic)
						double baseFare;
						if (distance <= 5) {
							baseFare = 50.0; // Fixed fare for short distances
						} else {
							baseFare = 50.0 + (distance - 5) * 12.0; // Per KM pricing after 5km
						}

						// Apply vehicle type multiplier
						double calculatedFare = baseFare * baseMultiplier;

						// 5. Surge Pricing Check
						System.out.print("Is it peak hours? (yes/no or 1/0): ");
						String isPeak = scanner.nextLine().trim().toLowerCase();
						double finalFare;

						if (isPeak.equals("yes") || isPeak.equals("1") || isPeak.equals("true")) {
							finalFare = calculatedFare * 1.5; // +50% surge
							System.out.println("Surge pricing is active due to high demand.");
						} else {
							finalFare = calculatedFare;
						}

						// 6. User Ride Confirmation
						System.out.printf("\nEstimated Fare for your %s ride: $%.2f\n", vehicle.toUpperCase(),
								finalFare);
						System.out.print("Confirm booking? (yes/no): ");
						String confirm = scanner.nextLine().trim().toLowerCase();

						if (confirm.equals("yes") || confirm.equals("y")) {
							System.out.println("Booking confirmed! Matching you with a driver...");

							// 8. Cancellation Scenario Part 1 (Before assignment)
							System.out.print("Do you want to cancel the ride now? (yes/no): ");
							String cancelEarly = scanner.nextLine().trim().toLowerCase();

							if (cancelEarly.equals("yes") || cancelEarly.equals("y")) {
								System.out.println("Ride cancelled. No cancellation charge applied.");
							} else {
								// 7. Driver Acceptance Simulation
								System.out.print("Has a driver accepted your request? (yes/no): ");
								String driverAccepted = scanner.nextLine().trim().toLowerCase();

								if (driverAccepted.equals("yes") || driverAccepted.equals("y")) {
									System.out.println("Driver assigned and on the way!");

									// 8. Cancellation Scenario Part 2 (After assignment)
									System.out.print("Do you want to cancel the ride after assignment? (yes/no): ");
									String cancelLate = scanner.nextLine().trim().toLowerCase();

									if (cancelLate.equals("yes") || cancelLate.equals("y")) {
										System.out.println(
												"Ride cancelled. A cancellation fee of $5.00 has been applied.");
									} else {
										System.out.println("\n--- Ride in Progress ---");
										System.out.println("You have reached your destination.");

										// 10. Payment Scenario
										System.out.print("Select payment method (Cash / Online): ");
										String payMethod = scanner.nextLine().trim().toLowerCase();
										boolean paymentSuccess = false;

										if (payMethod.equals("online")) {
											System.out.print("Was the online payment successful? (yes/no): ");
											String payStatus = scanner.nextLine().trim().toLowerCase();
											if (payStatus.equals("yes") || payStatus.equals("y")) {
												paymentSuccess = true;
												System.out.println("Payment successful online.");
											} else {
												System.out.println("Retry payment failed. Please pay cash to driver.");
												paymentSuccess = true; // Resolved via cash fallback
											}
										} else {
											System.out.printf("Please pay $%.2f cash to the driver.\n", finalFare);
											paymentSuccess = true;
										}

										// 12. Final Ride Completion
										if (paymentSuccess) {
											System.out.println("\n--- Ride Summary ---");
											System.out.println("Vehicle: " + vehicle.toUpperCase());
											System.out.println("Distance: " + distance + " KM");
											System.out.printf("Total Paid: $%.2f\n", finalFare);
											System.out.println("Status: Completed Successfully");

											// 11. Rating System
											System.out.print("\nRate your ride (1–5): ");
											int rating = scanner.nextInt();
											if (rating < 3) {
												System.out.println(
														"We are sorry to hear that. We will improve our service!");
											} else {
												System.out.println("Thanks for your feedback! Have a great day!");
											}
										} else {
											System.out.println("Ride not completed properly due to payment issues.");
										}
									}
								} else {
									System.out.println(
											"Searching for another driver... No driver accepted. Please try again later.");
								}
							}
						} else {
							System.out.println("Ride cancelled by user.");
						}
					}
				}
			} else {
				System.out.println("No drivers available at the moment.");
			}
		} else {
			System.out.println("Service not available in your location.");
		}
		scanner.close();
	}
}
