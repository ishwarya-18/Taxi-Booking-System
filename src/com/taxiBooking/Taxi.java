package com.taxiBooking;

import java.util.ArrayList;
import java.util.List;

public class Taxi {
	int id;
	int totalEarning = 0;
	char currentPos = 'A';
	List<Booking> bookings = new ArrayList<>();
	
	Taxi(int id) {
		this.id = id;
	}
	
	public boolean isAvailable(int requestTime) {
		if(bookings.isEmpty()) return true;
		Booking lastBooking = bookings.get(bookings.size()-1);
		return lastBooking.dropTime<=requestTime;
	}
	
	public int calculateAmount(char to, char from) {
		int distance = Math.abs(to - from)*15;
		return 100+Math.max(0, (distance-5)*10);
	}
	
	public void addBooking(Booking booking) {
		bookings.add(booking);
		totalEarning += booking.amount;
		currentPos = booking.drop;
	}
}
