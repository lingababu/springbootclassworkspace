package com.Movie;


public class MovieModel {

	public final int year;
	public final String movieName;

	public MovieModel(int year, String movieName) {

		this.year=year;
		this.movieName =movieName;	
	}

	public int getYear() {
		return year;
	}

	public String getMovieName() {
		return movieName;
	} 
}
