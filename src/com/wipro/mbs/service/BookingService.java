package com.wipro.mbs.service;
import java.util.ArrayList;

import com.wipro.mbs.entity.Booking;
import com.wipro.mbs.entity.Movie;
import com.wipro.mbs.entity.Show;
import com.wipro.mbs.entity.User;
import com.wipro.mbs.util.InvalidUserException;
import com.wipro.mbs.util.ShowFullException;
import com.wipro.mbs.util.ShowNotFoundException;
import com.wipro.mbs.util.BookingNotFoundException;
import com.wipro.mbs.util.BookingOperationException;
public class BookingService {
	
	private ArrayList<User>users;
	private ArrayList<Movie>movies;
	private ArrayList<Show>shows;
	private ArrayList<Booking>bookings;
	
	public BookingService(ArrayList<User>users, ArrayList<Movie> movies,ArrayList<Show> shows, ArrayList<Booking>bookings) {
		this.users=users;
		this.movies=movies;
		this.shows=shows;
		this.bookings=bookings;
	}
	public boolean ValidateUser(String userId) throws InvalidUserException{
		for(User i:users) {
			if(i.getUserId().equals(userId)) {
				return true;
			}
		}
		throw new InvalidUserException();
	}
	public Show findShow(String showId)throws ShowNotFoundException{
		for(Show i:shows) {
			if(i.getShowId().equals(showId)) {
				return i;
			}
		}
		throw new ShowNotFoundException();
	}
	public Booking bookTicket(String userId, String showId, int seats)throws Exception{
		ValidateUser(userId);
		Show show=findShow(showId);
		if(seats<=0) {
			throw new BookingOperationException();
		}
		if(show.getAvailableSeats() < seats) {
			throw new ShowFullException();
		}
		double totalFare = show.getTicketPrice() * seats;
		show.setAvailableSeats(show.getAvailableSeats() - seats);
		String bookingId = "New" + (bookings.size() + 1);
		Booking book=new Booking(
				bookingId,
				userId,
				showId,
				seats,
				totalFare
				);
		bookings.add(book);
		return book;
	}
	public double calculateFare(Show show, int seats) {
		double totalFare=show.getTicketPrice()*seats;
		return totalFare;
	}
	public void cancelBooking(String bookingId)throws BookingNotFoundException{
		Booking cancelTicket=null;
		for(Booking i:bookings) {
			if(i.getBookingId().equals(bookingId)) {
				cancelTicket=i;
				break;
			}
		}
		if(cancelTicket==null) {
			throw new BookingNotFoundException();
		}
		for(Show i:shows) {
			if(i.getShowId().equals(cancelTicket.getShowId())) {
				i.setAvailableSeats(
						i.getAvailableSeats()+cancelTicket.getSeatsBooked()
						);
				break;
			}
		}
		bookings.remove(cancelTicket);
	}
	public void printUserBookings(String userId) {
		boolean data=false;
		for(Booking i:bookings) {
			if(i.getUserId().equals(userId)) {
				data=true;
				Show show=null;
				for(Show s:shows) {
					if(s.getShowId().equals(i.getShowId())) {
						show=s;
						break;
					}
				}
				String movie="";
				if(show!=null) {
					for(Movie m:movies) {
						if(m.getMovieId().equals(show.getMovieId())) {
							movie=m.getMovieId();
							break;
						}
					}
				}
				System.out.println("Booking:"+i.getBookingId());
				System.out.println("Movie Name:"+movie);
				System.out.println("Show Time: " +(show != null ? show.getShowTime() : ""));
				System.out.println("Seats:"+i.getSeatsBooked());
				System.out.println("Total Rate:"+i.getTotalFare());
				System.out.println("-----------------------------");
			}
		}
		if(!data) {
			System.out.println("No data for the following UserID:"+userId);
		}
	}
}
