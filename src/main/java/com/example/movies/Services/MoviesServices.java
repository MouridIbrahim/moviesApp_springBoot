package com.example.movies.Services;

import com.example.movies.Model.Movie;
import com.example.movies.Repository.MovieRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MoviesServices {
    @Autowired
    private MovieRepository movieRepository;


    public Movie addMovie(Movie movie){
        return movieRepository.save(movie);
    }

    @PostConstruct
    public void init() {
        movieRepository.save(new Movie("The GOAT", 2006));
        movieRepository.save(new Movie("Inception", 2010));
        movieRepository.save(new Movie("Interstellar", 2014));
        movieRepository.save(new Movie("The Dark Knight", 2008));
        movieRepository.save(new Movie("Pulp Fiction", 1994));
        movieRepository.save(new Movie("Fight Club", 1999));
        movieRepository.save(new Movie("Gladiator", 2000));
        movieRepository.save(new Movie("Forrest Gump", 1994));
        movieRepository.save(new Movie("The Shawshank Redemption", 1994));
        movieRepository.save(new Movie("The Godfather", 1972));
        movieRepository.save(new Movie("Titanic", 1997));
        movieRepository.save(new Movie("Jurassic Park", 1993));
        movieRepository.save(new Movie("Schindler's List", 1993));
        movieRepository.save(new Movie("Saving Private Ryan", 1998));
        movieRepository.save(new Movie("The Matrix", 1999));
        movieRepository.save(new Movie("Goodfellas", 1990));
        movieRepository.save(new Movie("The Silence of the Lambs", 1991));
        movieRepository.save(new Movie("Casablanca", 1942));
        movieRepository.save(new Movie("Gone with the Wind", 1939));
        movieRepository.save(new Movie("Citizen Kane", 1941));
        movieRepository.save(new Movie("Star Wars: Episode IV", 1977));
        movieRepository.save(new Movie("The Lord of the Rings: The Fellowship of the Ring", 2001));
        movieRepository.save(new Movie("The Lord of the Rings: The Two Towers", 2002));
        movieRepository.save(new Movie("The Lord of the Rings: The Return of the King", 2003));
        movieRepository.save(new Movie("The Avengers", 2012));
        movieRepository.save(new Movie("The Social Network", 2010));
        movieRepository.save(new Movie("La La Land", 2016));
        movieRepository.save(new Movie("Moonlight", 2016));
        movieRepository.save(new Movie("Get Out", 2017));
        movieRepository.save(new Movie("Black Panther", 2018));
        movieRepository.save(new Movie("Parasite", 2019));
        movieRepository.save(new Movie("1917", 2019));
        movieRepository.save(new Movie("No Time to Die", 2021));
        movieRepository.save(new Movie("Dune: Part One", 2021));
        movieRepository.save(new Movie("Everything Everywhere All at Once", 2022));
        movieRepository.save(new Movie("Oppenheimer", 2023));
        movieRepository.save(new Movie("Barbie", 2023));
        movieRepository.save(new Movie("The Batman", 2022));
        movieRepository.save(new Movie("Spider-Man: No Way Home", 2021));
        movieRepository.save(new Movie("Tenet", 2020));
        movieRepository.save(new Movie("Mad Max: Fury Road", 2015));
        movieRepository.save(new Movie("Blade Runner 2049", 2017));
        movieRepository.save(new Movie("Logan", 2017));
        movieRepository.save(new Movie("A Star is Born", 2018));
        movieRepository.save(new Movie("Bohemian Rhapsody", 2018));
        movieRepository.save(new Movie("Green Book", 2018));
        movieRepository.save(new Movie("The Shape of Water", 2017));
        movieRepository.save(new Movie("Arrival", 2016));
        movieRepository.save(new Movie("La Haine", 1995));
        movieRepository.save(new Movie("Amélie", 2001));movieRepository.save(new Movie("The GOAT", 2006));
        movieRepository.save(new Movie("Inception", 2010));
        movieRepository.save(new Movie("Interstellar", 2014));
        movieRepository.save(new Movie("The Dark Knight", 2008));
        movieRepository.save(new Movie("Pulp Fiction", 1994));
        movieRepository.save(new Movie("Fight Club", 1999));
        movieRepository.save(new Movie("Gladiator", 2000));
        movieRepository.save(new Movie("Forrest Gump", 1994));
        movieRepository.save(new Movie("The Shawshank Redemption", 1994));
        movieRepository.save(new Movie("The Godfather", 1972));
        movieRepository.save(new Movie("Titanic", 1997));
        movieRepository.save(new Movie("Jurassic Park", 1993));
        movieRepository.save(new Movie("Schindler's List", 1993));
        movieRepository.save(new Movie("Saving Private Ryan", 1998));
        movieRepository.save(new Movie("The Matrix", 1999));
        movieRepository.save(new Movie("Goodfellas", 1990));
        movieRepository.save(new Movie("The Silence of the Lambs", 1991));
        movieRepository.save(new Movie("Casablanca", 1942));
        movieRepository.save(new Movie("Gone with the Wind", 1939));
        movieRepository.save(new Movie("Citizen Kane", 1941));
        movieRepository.save(new Movie("Star Wars: Episode IV", 1977));
        movieRepository.save(new Movie("The Lord of the Rings: The Fellowship of the Ring", 2001));
        movieRepository.save(new Movie("The Lord of the Rings: The Two Towers", 2002));
        movieRepository.save(new Movie("The Lord of the Rings: The Return of the King", 2003));
        movieRepository.save(new Movie("The Avengers", 2012));
        movieRepository.save(new Movie("The Social Network", 2010));
        movieRepository.save(new Movie("La La Land", 2016));
        movieRepository.save(new Movie("Moonlight", 2016));
        movieRepository.save(new Movie("Get Out", 2017));
        movieRepository.save(new Movie("Black Panther", 2018));
        movieRepository.save(new Movie("Parasite", 2019));
        movieRepository.save(new Movie("1917", 2019));
        movieRepository.save(new Movie("No Time to Die", 2021));
        movieRepository.save(new Movie("Dune: Part One", 2021));
        movieRepository.save(new Movie("Everything Everywhere All at Once", 2022));
        movieRepository.save(new Movie("Oppenheimer", 2023));
        movieRepository.save(new Movie("Barbie", 2023));
        movieRepository.save(new Movie("The Batman", 2022));
        movieRepository.save(new Movie("Spider-Man: No Way Home", 2021));
        movieRepository.save(new Movie("Tenet", 2020));
        movieRepository.save(new Movie("Mad Max: Fury Road", 2015));
        movieRepository.save(new Movie("Blade Runner 2049", 2017));
        movieRepository.save(new Movie("Logan", 2017));
        movieRepository.save(new Movie("A Star is Born", 2018));
        movieRepository.save(new Movie("Bohemian Rhapsody", 2018));
        movieRepository.save(new Movie("Green Book", 2018));
        movieRepository.save(new Movie("The Shape of Water", 2017));
        movieRepository.save(new Movie("Arrival", 2016));
        movieRepository.save(new Movie("La Haine", 1995));
        movieRepository.save(new Movie("Amélie", 2001));
    }

    public List<Movie> findAll(){
        return movieRepository.findAll();
    }
    public Movie findById(Long id){
        return movieRepository.findById(id).orElse(null);
    }
    public void DeleteMovie(Long id){
        movieRepository.deleteById(id);
    }


}
