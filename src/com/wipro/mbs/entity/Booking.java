package com.wipro.mbs.entity;

public class Booking {
	private String bookingId;
	private String userId;
	private String showId;
	private int seatsBooked;
	private double totalFare;
	
	public Booking(String bookingId) {
		this.bookingId = bookingId;
	}

	public Booking(String bookingId, String userId) {
		this.bookingId = bookingId;
		this.userId = userId;
	}

	public Booking(String bookingId, String userId, String showId) {
		this.bookingId = bookingId;
		this.userId = userId;
		this.showId = showId;
	}
	public Booking(String bookingId, String userId, String showId, int seatsBooked) {
		this.bookingId = bookingId;
		this.userId = userId;
		this.showId = showId;
		this.seatsBooked = seatsBooked;
	}

	public Booking(String bookingId, String userId, String showId, int seatsBooked, double totalFare) {
		this.bookingId = bookingId;
		this.userId = userId;
		this.showId = showId;
		this.seatsBooked = seatsBooked;
		this.totalFare = totalFare;
	}

	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getShowId() {
		return showId;
	}

	public void setShowId(String showId) {
		this.showId = showId;
	}

	public int getSeatsBooked() {
		return seatsBooked;
	}

	public void setSeatsBooked(int seatsBooked) {
		this.seatsBooked = seatsBooked;
	}

	public double getTotalFare() {
		return totalFare;
	}

	public void setTotalFare(double totalFare) {
		this.totalFare = totalFare;
	}

	@Override
	public String toString() {
		return "Booking [bookingId=" + bookingId + ", userId=" + userId + ", showId=" + showId + ", seatsBooked="
				+ seatsBooked + ", totalFare=" + totalFare + "]";
	}
}
