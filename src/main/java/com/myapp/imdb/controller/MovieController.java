package com.myapp.imdb.controller;

import com.myapp.imdb.model.Movie;
import com.myapp.imdb.model.CastMember;
import com.myapp.imdb.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

// controller - handles all http requests
// this is like the entry point for api calls

@RestController
@RequestMapping("/api") // base url is /api
public class MovieController {

    @Autowired
    private MovieService movieService;

    // ============================================================
    //                     MOVIE ENDPOINTS
    // ============================================================

    // POST /api/movies - add a new movie
    // Body: { "title": "Inception", "genre": "Sci-Fi", "releaseYear": 2010, "description": "..." }
    @PostMapping("/movies")
    public ResponseEntity<Movie> addMovie(@RequestBody Movie movie) {
        Movie saved = movieService.addMovie(movie);
        return ResponseEntity.ok(saved);
    }

    // GET /api/movies - get all movies
    @GetMapping("/movies")
    public ResponseEntity<List<Movie>> getAllMovies() {
        List<Movie> movies = movieService.getAllMovies();
        return ResponseEntity.ok(movies);
    }

    // GET /api/movies/1 - get movie by id
    @GetMapping("/movies/{id}")
    public ResponseEntity<?> getMovieById(@PathVariable Long id) {
        try {
            Movie movie = movieService.getMovieById(id);
            return ResponseEntity.ok(movie);
        } catch (RuntimeException e) {
            // return error message if not found
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(404).body(error);
        }
    }

    // GET /api/movies/genre/Action - get all action movies
    @GetMapping("/movies/genre/{genre}")
    public ResponseEntity<List<Movie>> getByGenre(@PathVariable String genre) {
        List<Movie> movies = movieService.getMoviesByGenre(genre);
        return ResponseEntity.ok(movies);
    }

    // GET /api/movies/search?title=inception - search movies
    @GetMapping("/movies/search")
    public ResponseEntity<List<Movie>> searchMovies(@RequestParam String title) {
        List<Movie> movies = movieService.searchMovies(title);
        return ResponseEntity.ok(movies);
    }

    // PUT /api/movies/1 - update movie details
    // Body: same as add movie
    @PutMapping("/movies/{id}")
    public ResponseEntity<?> updateMovie(@PathVariable Long id, @RequestBody Movie movie) {
        try {
            Movie updated = movieService.updateMovie(id, movie);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(404).body(error);
        }
    }

    // DELETE /api/movies/1 - delete a movie
    @DeleteMapping("/movies/{id}")
    public ResponseEntity<Map<String, String>> deleteMovie(@PathVariable Long id) {
        String msg = movieService.deleteMovie(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", msg);
        return ResponseEntity.ok(response);
    }

    // ============================================================
    //                     RATING ENDPOINTS
    // ============================================================

    // POST /api/movies/1/rate - rate a movie
    // Body: { "rating": 8.5 }
    @PostMapping("/movies/{id}/rate")
    public ResponseEntity<?> rateMovie(@PathVariable Long id, @RequestBody Map<String, Double> body) {
        try {
            Double ratingValue = body.get("rating");
            if (ratingValue == null) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Please send rating in body like: { \"rating\": 8.5 }");
                return ResponseEntity.badRequest().body(error);
            }
            Movie movie = movieService.rateMovie(id, ratingValue);
            return ResponseEntity.ok(movie);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // ============================================================
    //                     CAST ENDPOINTS
    // ============================================================

    // POST /api/movies/1/cast - add cast to a movie
    // Body: { "name": "Leonardo DiCaprio", "role": "Actor", "character": "Cobb" }
    @PostMapping("/movies/{movieId}/cast")
    public ResponseEntity<?> addCast(@PathVariable Long movieId, @RequestBody CastMember castMember) {
        try {
            CastMember saved = movieService.addCastMember(movieId, castMember);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(404).body(error);
        }
    }

    // GET /api/movies/1/cast - get all cast of a movie
    @GetMapping("/movies/{movieId}/cast")
    public ResponseEntity<?> getCast(@PathVariable Long movieId) {
        try {
            List<CastMember> cast = movieService.getCastByMovie(movieId);
            return ResponseEntity.ok(cast);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(404).body(error);
        }
    }

    // DELETE /api/cast/1 - remove a cast member
    @DeleteMapping("/cast/{castId}")
    public ResponseEntity<Map<String, String>> deleteCast(@PathVariable Long castId) {
        String msg = movieService.deleteCastMember(castId);
        Map<String, String> response = new HashMap<>();
        response.put("message", msg);
        return ResponseEntity.ok(response);
    }

}
