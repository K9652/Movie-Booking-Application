package com.demo.moviebookingapp1.service;

import java.util.List;
import java.util.Optional;

import com.demo.moviebookingapp1.entity.Movie;

public interface MovieService {
	Optional<Movie> saveMovie(Movie movie);

    Optional<Movie> findMovieById(int id);

    List<Movie> findAllMovies();

    Optional<Movie> updateMovie(Movie movie);

    Optional<Movie> deleteMovie(int id);
}

