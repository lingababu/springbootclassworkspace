package com.Movie;

import java.util.List;

public class MovieFilter {
	
	private MovieFinder movieFinder;
	
	public MovieFilter(MovieFinder movieFinder) {
		
		this.movieFinder = movieFinder;
	}
	
	public void showMovieDetails(int year) {
		
		List<MovieModel> showMovieData =  movieFinder.getMovieDetails();
		
		for(MovieModel movie: showMovieData) {
			
			if(movie.getYear() == year) {
				System.out.println("Movie year: "+movie.getYear());
				System.out.println("Movie name: "+ movie.movieName);
				System.out.println();
			}
		}
		
	}

}
