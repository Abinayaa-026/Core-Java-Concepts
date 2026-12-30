package com.java.basics;

public class Variables {
	
	// Instance Variable - Declared inside a class but outside methods, without static.
	String ownerName = "Surya";
	
	// Static Variable - Declared inside a class using the static keyword.
	static String car = "Thaar";
	
	public static void main(String[] args) {
		
		// Local Variables - Declared inside a method, constructor or block.
		int days = 2;
		double ratings = 5.0;
		char bookingId = 'A';
		boolean isBooking = true;
		
		// Creating object 
		Variables obj = new Variables();
		
		System.out.println("Name: " + obj.ownerName);
		System.out.println("Car: " + car);
		System.out.println("Days: " + days);
		System.out.println("Ratings: " + ratings);
		System.out.println("BookingId: " + bookingId);
		System.out.println("IsBooking: " + isBooking);
	}

}
