package com.myapp.imdb.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

// cast member entity
// removed lombok @Data - wrote getters setters manually

@Entity
@Table(name = "cast_members")
public class CastMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String role; // Actor, Director, Producer etc

    @Column(name = "character_name") // 'character' is a reserved word in mysql so renamed it
    private String character;

    @ManyToOne
    @JoinColumn(name = "movie_id")
    @JsonIgnore // without this it shows infinite loop in json lol
    private Movie movie;

    // ---------- getters and setters ----------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getCharacter() { return character; }
    public void setCharacter(String character) { this.character = character; }

    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }

}
