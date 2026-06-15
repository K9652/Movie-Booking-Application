package com.demo.moviebookingapp1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.moviebookingapp1.entity.Movie;
import com.demo.moviebookingapp1.exception.MovieNotFoundException;
import com.demo.moviebookingapp1.service.MovieService;

@RestController
@RequestMapping("/movie")
public class MovieController {

    @Autowired
    private MovieService service;

    @PostMapping("/save")
    public Movie saveMovie(@RequestBody Movie movie) {
        return service.saveMovie(movie)
                .orElseThrow(() -> new RuntimeException("Movie Not Saved"));
    }
    @GetMapping("/find/{id}")
    public Movie findMovie(@PathVariable int id) {
        return service.findMovieById(id)
                .orElseThrow(() -> new MovieNotFoundException("Movie with Id " + id + " Not Found"));
    }

    @GetMapping("/findAll")
    public List<Movie> findAllMovies() {
        return service.findAllMovies();
    }

    @PutMapping("/update")
    public Movie updateMovie(@RequestBody Movie movie) {
        return service.updateMovie(movie)
                .orElseThrow(() -> new RuntimeException("Movie Not Updated"));
    }

    @DeleteMapping("/delete/{id}")
    public Movie deleteMovie(@PathVariable int id) {
        return service.deleteMovie(id)
                .orElseThrow(() -> new RuntimeException("Movie Not Found"));
    }
}