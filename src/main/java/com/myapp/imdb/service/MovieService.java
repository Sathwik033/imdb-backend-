package com.myapp.imdb.service;

import com.myapp.imdb.model.Movie;
import com.myapp.imdb.model.CastMember;
import com.myapp.imdb.repository.MovieRepository;
import com.myapp.imdb.repository.CastMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

// service layer - all the business logic goes here
// controller calls service, service calls repository

@Service
public class MovieService {

    // injecting repository - sir said use @Autowired
    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private CastMemberRepository castMemberRepository;

    // ============ MOVIE METHODS ============

    // add a new movie
    public Movie addMovie(Movie movie) {
        System.out.println("Adding movie: " + movie.getTitle()); // debug print
        return movieRepository.save(movie);
    }

    // get all movies
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // get movie by id
    public Movie getMovieById(Long id) {
        Optional<Movie> movie = movieRepository.findById(id);
        if (movie.isPresent()) {
            return movie.get();
        } else {
            // throw exception if not found
            throw new RuntimeException("Movie not found with id: " + id);
        }
    }

    // get movies by genre
    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenreIgnoreCase(genre);
    }

    // search movies by name
    public List<Movie> searchMovies(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title);
    }

    // delete a movie
    public String deleteMovie(Long id) {
        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
            return "Movie deleted successfully!";
        }
        return "Movie not found!";
    }

    // update movie info
    public Movie updateMovie(Long id, Movie updatedMovie) {
        Movie existing = getMovieById(id); // will throw error if not found

        // update the fields
        existing.setTitle(updatedMovie.getTitle());
        existing.setGenre(updatedMovie.getGenre());
        existing.setReleaseYear(updatedMovie.getReleaseYear());
        existing.setDescription(updatedMovie.getDescription());

        return movieRepository.save(existing);
    }

    // ============ RATING METHODS ============

    // add rating to a movie - rating should be between 1 and 10
    public Movie rateMovie(Long movieId, double ratingValue) {

        // check if rating is valid
        if (ratingValue < 1 || ratingValue > 10) {
            throw new RuntimeException("Rating must be between 1 and 10!");
        }

        Movie movie = getMovieById(movieId);

        // calculate new average rating
        // formula: newAvg = (oldSum + newRating) / (oldCount + 1)
        double newSum = movie.getRatingSum() + ratingValue;
        int newCount = movie.getTotalRatings() + 1;
        double newAvg = newSum / newCount;

        // round to 1 decimal place like imdb does
        newAvg = Math.round(newAvg * 10.0) / 10.0;

        movie.setRatingSum(newSum);
        movie.setTotalRatings(newCount);
        movie.setRating(newAvg);

        return movieRepository.save(movie);
    }

    // ============ CAST METHODS ============

    // add cast member to a movie
    public CastMember addCastMember(Long movieId, CastMember castMember) {
        Movie movie = getMovieById(movieId);
        castMember.setMovie(movie); // link cast to movie
        return castMemberRepository.save(castMember);
    }

    // get cast of a movie
    public List<CastMember> getCastByMovie(Long movieId) {
        // check movie exists first
        getMovieById(movieId);
        return castMemberRepository.findByMovieId(movieId);
    }

    // delete cast member
    public String deleteCastMember(Long castId) {
        if (castMemberRepository.existsById(castId)) {
            castMemberRepository.deleteById(castId);
            return "Cast member removed!";
        }
        return "Cast member not found!";
    }

}
