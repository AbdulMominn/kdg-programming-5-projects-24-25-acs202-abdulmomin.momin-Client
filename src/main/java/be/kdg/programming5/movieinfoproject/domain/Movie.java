package be.kdg.programming5.movieinfoproject.domain;


import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.security.PrivilegedAction;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movieid")
    private int movieId;

    private int duration;
    private double budget;
    private String title;

    @Column(name = "releasedate")
    private LocalDate releaseDate;
    @Enumerated(EnumType.STRING)
    private Genre genre;


    @OneToMany(mappedBy = "movie", fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<MovieActor> movieActors = new ArrayList<>();


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "directorid", nullable = false)
    private Director director;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "maintainer_id", nullable = false)
    private User maintainer;



    //CONSTRUCTORS

    public Movie( double budget, Director director, int duration, Genre genre, LocalDate releaseDate, String title) {
        this.budget = budget;
        this.director = director;
        this.duration = duration;
        this.genre = genre;
        this.releaseDate = releaseDate;
        this.title = title;
    }
    public Movie(double budget, int duration, Genre genre ,int movieId, LocalDate releaseDate, String title) {
        this.budget = budget;
        this.duration = duration;
        this.genre = genre;
        this.movieId = movieId;
        this.releaseDate = releaseDate;
        this.title = title;
    }
    public Movie() {}


    //GETTERS AND SETTERS

    public void setBudget(double budget) {
        this.budget = budget;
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

    public void setDirector(Director director) {
        this.director = director;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public List<MovieActor> getMovieActors() {
        return movieActors;
    }

    public User getMaintainer() {
        return maintainer;
    }

    public void setMaintainer(User maintainer) {
        this.maintainer = maintainer;
    }

    public void setMovieActors(List<MovieActor> movieActors) {
        this.movieActors = movieActors;
    }

    //    public void addActor(Actor actor) {
//        actors.add(actor);
//    }

    @Override
    public String toString() {
        return "Movie{" +
                ", duration=" + duration +
                ", budget=" + budget +
                ", title='" + title + '\'' +
                ", releaseDate=" + releaseDate +
                ", genre=" + genre +
                '}' + (director == null ? "<no director>" : director);
    }

}


