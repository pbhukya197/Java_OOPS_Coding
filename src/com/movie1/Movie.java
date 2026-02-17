package com.movie1;

import java.time.Year;
import java.util.ArrayList;

public class Movie {
	
	private String title;
	private String director;
	private int year_of_release;
	private double duration;
	private String genre;
	private String language;
	private ArrayList<Double> ratings;
	
	// Parametrized constructors
	public Movie(String title,String direcor,int year_of_release,double duration,String genre,String language) {
		this.title = title;
		this.director = direcor;
		this.year_of_release = year_of_release;
		this.duration = duration;
		this.genre = genre;
		this.language = language;
		this.ratings = new ArrayList<>();
	}

	//Getters
	public String getTitle() {
		return title;
	}
	
	public String getDirector() {
		return director;
	}
	
	public int getYear_of_release() {
		return year_of_release;
	}
	
	public double getDuration() {
		return duration;
	}
	
	public String getGenre() {
		return genre;
	}
	
	public String getLanguage() {
		return language;
	}
	
	
	// Setters
	public void setTitle(String title) {
		this.title = title;
	}
	public void setDirector(String director) {
		this.director = director;
	}

	public void setYear_of_release(int year_of_release) {
		if(year_of_release > 0) {
		this.year_of_release = year_of_release;
		}
	}

	public void setDuration(double duration) {
		if(duration > 0) {
		this.duration = duration;
		}
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	//add rating
	public void addratings(double r) {
		if(r >= 0.0 && r <= 5.0) {
			ratings.add(r);
		}
	}
	
	//calculate movie_age
	public int movie_age() {
		return Year.now().getValue() - year_of_release;
	}
	
	//calculate average_rating
	public double getaverage_rating() {
		if(ratings.isEmpty()) {
			return 0.0;
		}
		int sum = 0;
		for( double rating : ratings) {
			sum += rating;
		}
		return sum/ratings.size();
	}
	
	
}
