package com.Movie.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.Movie.MovieFilter;

public class MovieApp {

	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		
		Object object = context.getBean("movieFilter");
		
		MovieFilter movie = (MovieFilter) object;
		
		movie.showMovieDetails(2011);

	}

}
