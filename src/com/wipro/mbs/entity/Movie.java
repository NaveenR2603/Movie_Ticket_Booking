package com.wipro.mbs.entity;

public class Movie {
	private String movieId;
	private String title;
	private String genre;
	private int durationMinutes;
	
	public Movie(String movieId) {
		this.movieId = movieId;
	}
	public Movie(String movieId, String title) {
		this.movieId = movieId;
		this.title = title;
	}
	public Movie(String movieId, String title, String genre) {
		this.movieId = movieId;
		this.title = title;
		this.genre = genre;
	}
	public Movie(String movieId, String title, String genre, int durationMinutes) {
		this.movieId = movieId;
		this.title = title;
		this.genre = genre;
		this.durationMinutes = durationMinutes;
	}
	public String getMovieId() {
		return movieId;
	}
	public void setMovieId(String movieId) {
		this.movieId = movieId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public int getDurationMinutes() {
		return durationMinutes;
	}
	public void setDurationMinutes(int durationMinutes) {
		this.durationMinutes = durationMinutes;
	}
	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", title=" + title + ", genre=" + genre + ", durationMinutes="
				+ durationMinutes + "]";
	}
}
