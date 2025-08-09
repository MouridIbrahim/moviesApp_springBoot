package com.example.movies.Controller;


import com.example.movies.Model.Movie;
import com.example.movies.Services.MoviesServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class Controller {
    @Autowired
    private MoviesServices moviesServices;

    @GetMapping
    public List<Movie> getAllMovies(){
        return moviesServices.findAll();
    }

    @GetMapping("/{id}")
    public Movie findMovieByID(@PathVariable Long id){
        return moviesServices.findById(id);
    }

    @PostMapping
    public Movie addMovie(Movie movie){
        return moviesServices.addMovie(movie);
    }

    @DeleteMapping("/{id}")
    public void deleteMovieByID(Long id){
        moviesServices.DeleteMovie(id);
    }
}
