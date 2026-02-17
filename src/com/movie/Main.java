package com.movie;

public class Main {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		
		Movie movie1 = new Movie("GabbarSingh", "Harish Shankar", 148, 2012,"Action,Family and Comedy");
        movie1.addrating(5);
        movie1.addrating(4);
        movie1.addrating(5);

        Movie movie2 = new Movie("OG", "Sujeeth", 169, 2025,"Action and Family");
        movie2.addrating(5);
        movie2.addrating(5);
        movie2.addrating(4);

        Movie movie3 = new Movie("Avatar", "James Cameron", 162, 2009,"Scientific");
        movie3.addrating(4);
        movie3.addrating(3);

        movie1.display();
        movie2.display();
        movie3.display();
	}

}
