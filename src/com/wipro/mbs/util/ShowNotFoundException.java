package com.wipro.mbs.util;

public class ShowNotFoundException extends Exception{
	@Override
	public String toString() {
		return "ShowNotFoundException: Show is Full. Unable to Book the seat.";
	}
}
