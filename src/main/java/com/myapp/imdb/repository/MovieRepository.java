package com.myapp.imdb.repository;

import com.myapp.imdb.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

// repository - this handles all db queries
// jparepository gives us save, findById, findAll etc for free

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    // find movies by genre - like find all action movies
    List<Movie> findByGenreIgnoreCase(String genre);

    // search by title - ignoring case
    List<Movie> findByTitleContainingIgnoreCase(String title);

    // find by year
    List<Movie> findByReleaseYear(int year);

}
