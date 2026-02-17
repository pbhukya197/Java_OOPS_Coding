package com.movie1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Movie> movies = new ArrayList<>();
		System.out.println("Enter number of movies");
		int n = sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
			System.out.println("\nEnter details for Movie " + i);
			System.out.print("Title : ");
			String title = sc.nextLine();
			System.out.print("Director : ");
			String director = sc.nextLine();
			System.out.print("Year of Release : ");
			int year_of_release = sc.nextInt();
			System.out.print("Duration (in minutes) : ");
			double duration = sc.nextDouble();
			sc.nextLine();
			System.out.print("Genre : ");
			String genre = sc.nextLine();
			System.out.print("Language : ");
			String language = sc.nextLine();
			Movie movie= new Movie(title,director,year_of_release,duration,genre,language);
			System.out.print("How many Ratings : ");
			int rating_count = sc.nextInt();
			for(int j=1;j<=rating_count;j++) {
				System.out.print("Enter review " + j + " (0.0–5.0): ");
				double r = sc.nextDouble();
				movie.addratings(r);
			}
			sc.nextLine();
			movies.add(movie);
		}
		System.out.println("\n🎬 Movie Details");
        System.out.println("----------------------------");

        for (Movie movie : movies) {
            System.out.println("Title: " + movie.getTitle());
            System.out.println("Director: " + movie.getDirector());
            System.out.println("Release Year: " + movie.getYear_of_release());
            System.out.println("Duration: "+movie.getDuration());
            System.out.println("Genre: " + movie.getGenre());
            System.out.println("Language: " + movie.getLanguage());
            System.out.println("Average Rating: " + movie.getaverage_rating());
            System.out.println("Movie age: "+movie.movie_age());
            System.out.println("----------------------------");
        }
	}

}
