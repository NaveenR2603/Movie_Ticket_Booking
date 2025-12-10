package com.wipro.mbs.util;

public class BookingNotFoundException extends Exception{
	@Override
	public String toString() {
		return "BokkingNotFoundException: Booking is not Found or Already Exists.";
	}
}
