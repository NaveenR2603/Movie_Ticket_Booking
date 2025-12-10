package com.wipro.mbs.util;

public class BookingOperationException extends Exception {
	
	public String toString() {
		return "BookingOperationException: Invalid booking states (duplicate booking,invalid seat count, etc.)";
	}
}
