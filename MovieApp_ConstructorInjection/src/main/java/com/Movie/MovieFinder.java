package com.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieFinder {

	List<MovieModel> movieList;

	public MovieFinder() {
		
		this.movieList = new ArrayList<>();
		
		movieList.add(new MovieModel(2024, "Guntur Kaaram"));
		movieList.add(new MovieModel(2006, "Pokiri"));
		movieList.add(new MovieModel(2011, "Dokkudu"));
		movieList.add(new MovieModel(2015, "Srimanthudu"));
	}
	
//	public void addMovie(MovieModel movieModel) {
//		
//		movieList.add(new MovieModel(2024, "Guntur Kaaram"));
//		movieList.add(new MovieModel(2006, "Pokiri"));
//		movieList.add(new MovieModel(2011, "Dokkudu"));
//		movieList.add(new MovieModel(2015, "Srimanthudu"));
//		
//		//movieList.add(movieModel);
//	}
 
	public List<MovieModel> getMovieDetails(){

		List<MovieModel> data = new ArrayList<>();

		if(movieList.isEmpty()) {
			System.out.println("Movie list is empty.");
		}else {
			for(MovieModel movie :movieList) {
				data.add(movie);
			}
		}

		return data;	
	}
}
