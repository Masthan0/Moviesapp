package com.example.moviesapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.moviesapp.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Movie findByMovieName(String movieName);
}