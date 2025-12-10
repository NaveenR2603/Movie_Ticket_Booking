package com.wipro.mbs.entity;

public class Show {
	private String showId;
	private String movieId;
	private String showTime;
	private int totalSeats;
	private int availableSeats;
	private double ticketPrice;
	
	public Show(String showId) {
		this.showId = showId;
	}
	public Show(String showId, String movieId) {
		this.showId = showId;
		this.movieId = movieId;
	}
	public Show(String showId, String movieId, String showTime) {
		this.showId = showId;
		this.movieId = movieId;
		this.showTime = showTime;
	}
	public Show(String showId, String movieId, String showTime, int totalSeats) {
		this.showId = showId;
		this.movieId = movieId;
		this.showTime = showTime;
		this.totalSeats = totalSeats;
	}
	public Show(String showId, String movieId, String showTime, int totalSeats, int availableSeats) {
		this.showId = showId;
		this.movieId = movieId;
		this.showTime = showTime;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
	}
	public Show(String showId, String movieId, String showTime, int totalSeats, int availableSeats,
			double ticketPrice) {
		this.showId = showId;
		this.movieId = movieId;
		this.showTime = showTime;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
		this.ticketPrice = ticketPrice;
	}
	public String getShowId() {
		return showId;
	}
	public void setShowId(String showId) {
		this.showId = showId;
	}
	public String getMovieId() {
		return movieId;
	}
	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}
	public String getShowTime() {
		return showTime;
	}
	public void setShowTime(String showTime) {
		this.showTime = showTime;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public double getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	@Override
	public String toString() {
		return "Show [showId=" + showId + ", movieId=" + movieId + ", showTime=" + showTime + ", totalSeats="
				+ totalSeats + ", availableSeats=" + availableSeats + ", ticketPrice=" + ticketPrice + "]";
	}
}
