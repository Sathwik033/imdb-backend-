package com.myapp.imdb.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

// Movie table - stores movie info
// removed @Data lombok annotation because it was not working
// wrote getters and setters manually instead

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String genre;

    private int releaseYear;

    private String description;

    private double rating = 0.0;

    private int totalRatings = 0;

    private double ratingSum = 0.0;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<CastMember> castMembers = new ArrayList<>();

    // ---------- getters and setters ----------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getTotalRatings() { return totalRatings; }
    public void setTotalRatings(int totalRatings) { this.totalRatings = totalRatings; }

    public double getRatingSum() { return ratingSum; }
    public void setRatingSum(double ratingSum) { this.ratingSum = ratingSum; }

    public List<CastMember> getCastMembers() { return castMembers; }
    public void setCastMembers(List<CastMember> castMembers) { this.castMembers = castMembers; }

}
