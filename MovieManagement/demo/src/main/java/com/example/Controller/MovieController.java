package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Movie;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final ArrayList<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie(101, "RRR", "S. S. Rajamouli",
                "Action", 8.0));

        movies.add(new Movie(102, "Pushpa", "Sukumar",
                "Action", 7.6));

        movies.add(new Movie(103, "Jersey", "Gowtam Tinnanuri",
                "Drama", 8.5));
    }

    @GetMapping
    public ArrayList<Movie> getAllMovies() {
        return movies;
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable int id) {
        for (Movie m : movies) {
            if (m.getMovieId() == id) {
                return m;
            }
        }

        return null;
    }

    @GetMapping("/genre")
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre) {

        return movies.stream()
                .filter(m -> m.getGenre()
                        .equalsIgnoreCase(genre))
                .toList();
    }

    @PostMapping
    public String addMovie(@RequestBody Movie movie) {

        for (Movie m : movies) {
            if (m.getMovieId() == movie.getMovieId()) {
                return "Movie ID already exists";
            }
        }

        movies.add(movie);

        return "Movie added successfully";
    }

    @PutMapping("/{id}")
    public String updateMovie(
            @PathVariable int id,
            @RequestBody Movie movie) {

        for (Movie m : movies) {
            if (m.getMovieId() == id) {
                m.setMovieName(movie.getMovieName());
                m.setDirector(movie.getDirector());
                m.setGenre(movie.getGenre());
                m.setRating(movie.getRating());

                return "Movie updated successfully";
            }
        }

        return "Movie not found";
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {

        for (Movie m : movies) {
            if (m.getMovieId() == id) {
                movies.remove(m);
                return "Movie deleted successfully";
            }
        }

        return "Movie not found";
    }
}