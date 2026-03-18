package com.myapp.imdb.repository;

import com.myapp.imdb.model.CastMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CastMemberRepository extends JpaRepository<CastMember, Long> {

    // get all cast for a specific movie
    List<CastMember> findByMovieId(Long movieId);

}
