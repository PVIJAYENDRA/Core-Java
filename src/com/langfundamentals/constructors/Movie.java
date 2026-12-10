package com.langfundamentals.constructors;

public class Movie {

	String director;
	String producer;
	String hero;
	String heroine;
	String name;
	double budget;

	private Movie() {
		System.out.println("No arg constructor !!");
	}

	Movie(String director) {
		this.director = director;
	}

	protected Movie(Movie m, String producer, String hero) {
		this(m, "unknown");
		this.producer = producer;
		this.hero = hero;
	}

	public Movie(Movie m, String heroine) {
		this(m, "unknown", 100000.00);
		this.heroine = heroine;
	}

	Movie(Movie m, String name, double budget) {

		this.director = m.director;
		this.producer = m.producer;
		this.hero = m.hero;
		this.heroine = m.heroine;
		this.name = name;
		this.budget = budget;
	}

	public static void main(String[] args) {
		System.out.println("main method strated ");

		Movie m5 = new Movie();
		m5.movieInfo();

		Movie m = new Movie("S S RajaMouli");
		m.movieInfo();

		Movie m1 = new Movie(m, "D V V ", "Mahesh Babu");
		m1.movieInfo();

		Movie m2 = new Movie(m1, "Priyanka Chopra");
		m2.movieInfo();

		Movie m3 = new Movie(m2, "Varanasi", 50000000000.00);
		m3.movieInfo();

	}

	void movieInfo() {
		System.out.println("************************");
		System.out.println("Director of the Movie : " + director);
		System.out.println("Producer of the Movie : " + producer);
		System.out.println("Hero of the Movie : " + hero);
		System.out.println("Heroine of the movie : " + heroine);
		System.out.println("Name Of The Movie : " + name);
		System.out.println("Bidget of the movie : " + budget);
		System.out.println("*************************");
	}

}
