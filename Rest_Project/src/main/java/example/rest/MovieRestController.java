package example.rest;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = {"http://localhost:9000"})
public class MovieRestController {
	
	@GetMapping("/movie-api")
	public Collection<Movie> getAllMovies(){
		Collection<Movie> movieCollection = MovieRepository.getAllMovies();
	return movieCollection;
	}

	
	@GetMapping("/movie-api/{movie_id}")
		public Movie getSingleMovie (@PathVariable("movie_id")Integer movieId){
		Movie loadedMovie = MovieRepository.getOneMovie(movieId);
		return loadedMovie;
		
	}
//	
	 @RequestMapping("/movie-api/having-genre/{genre}")
	    public Collection<Movie> getAllMoviesByGenre(@PathVariable String genre) {
		        return MovieRepository.getAllMovies().stream()
		                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
		                .collect(Collectors.toList());
		 }
	//	 
	 @RequestMapping(value = "/movie-api" , method = RequestMethod.POST) //post request
	 public void addNewMovie(@RequestBody Movie movieObject) {
		 System.out.println("recieved movie :" +movieObject);
			MovieRepository.createNewMovie(movieObject);
			
		}
	 
	 @PutMapping("/movie-api")
	 public void updateMovie (@RequestBody Movie movieObject) {
		 MovieRepository movieRepository = new MovieRepository();
		 movieRepository.updateMovie(movieObject);
	 }
	 

	 @DeleteMapping("/movie-api")
	 public void DeleteMovie (@RequestBody Movie movieObject) {
		 MovieRepository movieRepository = new MovieRepository();
		 movieRepository.DeleteMovie(movieObject);
	 }
	 
	 
}
