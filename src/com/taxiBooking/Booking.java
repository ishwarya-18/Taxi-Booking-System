package com.taxiBooking;

public class Booking {
	int bookingId, customerId, taxiId, pickupTime, dropTime, amount;
	char pickup, drop;
	
	Booking(int bookingId, int customerId, int pickupTime, int dropTime, int amount, char pickup, char drop) {
		this.bookingId = bookingId;
		this.customerId = customerId;
		this.pickupTime = pickupTime;
		this.dropTime = dropTime;
		this.amount = amount;
		this.pickup = pickup;
		this.drop = drop;
	}
}
