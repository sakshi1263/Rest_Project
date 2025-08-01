package example.rest;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

public class MovieRepository {
	//this class is meant for holding several movie objects 
	
	
	private static Map<Integer, Movie> allMovies;
	
	static {
		allMovies = new HashMap<>();
		Movie m1 = new Movie (101,"LIFE OF PIE" ,"Emotional",125);
		Movie m2 = new Movie (102,"speed" ,"Action",85);
		Movie m3 = new Movie (103,"Predator" ,"Horror",105);
		Movie m4 = new Movie (104,"IronMan","Horror",195);
		Movie m5 = new Movie (105,"commando" ,"Horror",100);
		Movie m6 = new Movie (106,"inception" ,"thriller",15);
		
		
		allMovies.put(m1.getMovieId(),m1);
		allMovies.put(m2.getMovieId(),m2);
		allMovies.put(m3.getMovieId(),m3);
		allMovies.put(m4.getMovieId(),m4);
		allMovies.put(m5.getMovieId(),m5);
		allMovies.put(m6.getMovieId(),m6);
		
	}
	
	public static Collection<Movie> getAllMovies(){
		Collection<Movie> allAvailableMovies = allMovies.values();
		return allAvailableMovies;
		
	}
	
	public static Movie getOneMovie(Integer MovieId) {
		Movie foundMovie = allMovies.get(MovieId);
		return foundMovie;
		
	}

	public static void createNewMovie(Movie movieObject) {
		allMovies.put(movieObject.getMovieId(), movieObject);
		
	}
	
	public static void updateMovie(Movie movieObject) {
	    allMovies.put(movieObject.getMovieId(), movieObject);
	}

	public static void DeleteMovie(@PathVariable Movie movieObject) {
		MovieRepository.DeleteMovie(movieObject);
		
	}
	
}