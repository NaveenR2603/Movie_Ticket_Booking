package com.wipro.mbs.util;

public class ShowFullException extends Exception {
	@Override
	public String toString() {
		return "ShowFullException: Show is Fully Booked.Seat is filled Completely";
	}
}
