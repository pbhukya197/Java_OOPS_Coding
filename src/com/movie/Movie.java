package com.movie;

import java.util.List;
import java.time.Year;
import java.util.ArrayList;

public class Movie {
	
	private String title;
	private String director;
	private int duration;  // in minutes
	private int year_of_release;
	private String genre;
	private List<Double> ratings;
	
	// constructor
	public Movie(String title,String director,int duration,int year_of_release,String genre) {
		this.title = title;
		this.director = director;
		this.duration = duration;
		this.year_of_release = year_of_release;
		this.genre = genre;
		this.ratings = new ArrayList<>();
	}
	
	// Add movie rating
	public void addrating(double rating) {
		if(rating >= 0 && rating <=5) {
			ratings.add(rating);
		}else {
			System.out.println("Invalid rating for movie : "+title);
		}
	}
	
	// calculate movies age
	public int movies_age() {
		int currentYear = Year.now().getValue();
        return currentYear - year_of_release;
	}
	
	// calculate average rating
	public double getavgrating() {
		if(ratings.isEmpty()) {
			return 0.0;
		}
		int sum = 0;
		for(double rating : ratings) {
			sum += rating;
		}
		return sum/ratings.size();
	}
	
	// Display movie
	public void display() {
		 System.out.println("Title: " + title);
	        System.out.println("Director: " + director);
	        System.out.println("Duration: " + duration + " minutes");
	        System.out.println("Release Year: " + year_of_release);
	        System.out.println("Movie Age: " + movies_age() + " years");
	        System.out.println("Genre: "+genre);
	        System.out.println("Average Rating: " + getavgrating());
	        System.out.println("----------------------------");
	}

}
