package com.example.videogames.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;



@Entity
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long gameId;
// Ei edes toimi :(
    @NotBlank(message = "Title can't be empty")
    private String title;
    @NotBlank(message = "Genre can't be empty")
    private String genre;
    @NotBlank(message = "Platform can't be empty")
    private String platform;
    @NotNull(message = "Release year can't be empty")
    @Min(value = 1950, message = "1950 or later") @Max(value = 2025, message = "2025 or earlier") 
    private Integer releaseYear;
    @NotNull(message = "Rating can't be empty")
    @DecimalMin(value = "0.0", message = "Min rating 0.0")
    @DecimalMax(value = "10.0", message = "Max rating 10.0")
    private Double rating;
    public Game() {
    }

    public Game(String title, String genre, String platform, Integer releaseYear, Double rating) {
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
}
