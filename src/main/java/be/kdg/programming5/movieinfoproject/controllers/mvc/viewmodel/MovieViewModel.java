package be.kdg.programming5.movieinfoproject.controllers.mvc.viewmodel;


import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.domain.Genre;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class MovieViewModel {

    private int movieId;

    @Min(value =0, message = "Budget should be a positive number.")
    private double budget;

    private Director director;

    @Min(value = 5, message = "Duration should be more than 5")
    @Max(value = 500, message = "Duration should not exceed 500 minutes")
    private int duration;

    @NotNull(message = "Genre is required")
    private Genre genre;

    @NotNull(message = "Enter the Release date of the movie")
    private LocalDate releaseDate;

    @NotBlank(message = "Enter the Title of the movie")
    private String title;

    private boolean ModificationAllowed;


    public MovieViewModel(double budget, Director director, int duration, Genre genre, LocalDate releaseDate, String title , boolean modificationAllowed, int movieId) {
        this.budget = budget;
        this.director = director;
        this.duration = duration;
        this.genre = genre;
        ModificationAllowed = modificationAllowed;
        this.movieId = movieId;
        this.releaseDate = releaseDate;
        this.title = title;
    }

    public MovieViewModel() {
    }

    public boolean isModificationAllowed() {
        return ModificationAllowed;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public void setModificationAllowed(boolean modificationAllowed) {
        ModificationAllowed = modificationAllowed;
    }

    public double getBudget() {
        return budget;
    }

    public Director getDirector() {
        return director;
    }

    public int getDuration() {
        return duration;
    }

    public Genre getGenre() {
        return genre;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getTitle() {
        return title;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "MovieViewModel{" +
                "budget=" + budget +
                ", director=" + director +
                ", duration=" + duration +
                ", genre=" + genre +
                ", releaseDate=" + releaseDate +
                ", title='" + title + '\'' +
                '}';
    }
}


