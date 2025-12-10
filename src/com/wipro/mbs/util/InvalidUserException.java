package com.wipro.mbs.util;

public class InvalidUserException extends Exception{

	@Override
	public String toString() {
		return "InvalidUserException: Booking failed. User ID not found.";
	}
}
