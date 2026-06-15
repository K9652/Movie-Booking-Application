package com.demo.moviebookingapp1.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.moviebookingapp1.entity.Movie;
import com.demo.moviebookingapp1.repository.MovieRepository;
import com.demo.moviebookingapp1.service.MovieService;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository repository;

    @Override
    public Optional<Movie> saveMovie(Movie movie) {
        return Optional.of(repository.save(movie));
    }

    @Override
    public Optional<Movie> findMovieById(int id) {
        return repository.findById(id);
    }

    @Override
    public List<Movie> findAllMovies() {
        return repository.findAll();
    }

    @Override
    public Optional<Movie> updateMovie(Movie movie) {
        return Optional.of(repository.save(movie));
    }

    @Override
    public Optional<Movie> deleteMovie(int id) {
        Optional<Movie> movie = repository.findById(id);

        movie.ifPresent(m -> repository.delete(m));

        return movie;
    }
}
