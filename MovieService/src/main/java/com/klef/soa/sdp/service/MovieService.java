package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Movie;

public interface MovieService {

    Movie addMovie(Movie movie);

    Movie getMovieById(Long id);

    List<Movie> getAllMovies();

    Movie updateMovie(Long id, Movie movie);

    void deleteMovie(Long id);
}