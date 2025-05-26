package be.kdg.programming5.movieinfoproject.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "movie_actor", uniqueConstraints = {@UniqueConstraint(columnNames = {"movie_id", "actor_id"})})
public class MovieActor {
    //ATTRIBUTES
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String role;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "actor_id", nullable = false)
    private Actor actor;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;


    //CONSTRUCTORS

    public MovieActor(Actor actor, int id, Movie movie, String role) {
        this.actor = actor;
        this.id = id;
        this.movie = movie;
        this.role = role;
    }
    public MovieActor() {

    }



    //GETTERS AND SETTERS
    public Actor getActor() {
        return actor;
    }

    public void setActor(Actor actor) {
        this.actor = actor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "MovieActor{" +
                "actor=" + actor +
                ", id=" + id +
                ", role='" + role + '\'' +
                ", movie=" + movie +
                '}';
    }
}

