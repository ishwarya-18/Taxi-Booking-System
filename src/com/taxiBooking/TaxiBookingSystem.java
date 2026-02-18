package com.taxiBooking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaxiBookingSystem {
	static Scanner sc = new Scanner(System.in);
	static List<Taxi> taxis = new ArrayList<>();
	static int customerCounter = 1;
	static int bookingCounter = 1;
	
	public static void main(String[] args) {
		System.out.println("Enter number of taxi: ");
		int numTaxi = sc.nextInt();
		initializeTaxi(numTaxi);
		
		while(true) {
			System.out.println("Menu");
			System.out.println("1. Book Taxi");
			System.out.println("2. Display Booking Details");
			System.out.println("3. Exit");
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				bookTaxi();
				break;
			case 2:
				displayBookingDetails();
				break;
			case 3:
				System.out.println("Exiting...");
				return;
			}
		}
	}
	
	public static void initializeTaxi(int numTaxi) {
		for(int i=0;i<numTaxi;i++) {
			taxis.add(new Taxi(i+1));
		}
	}
	
	public static void bookTaxi() {
		int customerId = customerCounter++;
		System.out.println("Enter Starting point: ");
		char pickup = sc.next().toUpperCase().charAt(0);
		
		System.out.println("Enter destination point: ");
		char drop = sc.next().toUpperCase().charAt(0);
		
		System.out.println("Enter the Pickup Time: ");
		int pickupTime = sc.nextInt();
		Taxi selectedTaxi = null;
		int minDistance = Integer.MAX_VALUE;
		
		for(Taxi taxi:taxis) {
			if(taxi.isAvailable(pickupTime)) {
				int distance = Math.abs(taxi.currentPos - pickup);
				if(selectedTaxi==null || distance < minDistance || (distance == minDistance && taxi.totalEarning < selectedTaxi.totalEarning )) {
					selectedTaxi = taxi;
					minDistance = distance;
				}
			}
		}
		
		if(selectedTaxi == null) {
			System.out.println("No taxi Available..Booking cancelled");
			return;
		}
		
		int bookingId = bookingCounter++;
		int dropTime = pickupTime + Math.abs(drop - pickup);
		int amount = selectedTaxi.calculateAmount(drop, pickup);
		Booking booking = new Booking(bookingId, customerId, pickupTime, dropTime, amount, pickup, drop);
		selectedTaxi.addBooking(booking);
		
		System.out.println("Taxi: " + selectedTaxi.id + " is alloted");
	}
	
	public static void displayBookingDetails() {
		
		for(Taxi taxi : taxis) {
			System.out.println("Taxi- " + taxi.id + " TotalEarnings: " + taxi.totalEarning);
			System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s %-5s %n", "Customer_Id", "Booking_Id", "Pickup", "Drop", "PickupTime", "DropTime", "Amount");
			
			for(Booking booking:taxi.bookings) {
				System.out.printf("%-10d %-10d %-10c %-10c %-10d %-10d %-5d %n", 
				booking.customerId, booking.bookingId, booking.pickup, booking.drop, booking.pickupTime, booking.dropTime, booking.amount);
			}
		}
		
	}
}
