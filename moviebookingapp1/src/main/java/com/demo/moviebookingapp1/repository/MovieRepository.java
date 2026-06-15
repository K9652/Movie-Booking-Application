package com.demo.moviebookingapp1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.moviebookingapp1.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

}
