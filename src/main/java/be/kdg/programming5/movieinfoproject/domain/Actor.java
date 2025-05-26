package be.kdg.programming5.movieinfoproject.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "actors")
public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "actorid")
    private int actorId;

    private String name;
    private LocalDate birthdate;
    private String nationality;


    @OneToMany(mappedBy = "actor", orphanRemoval = true, fetch = FetchType.LAZY )
    private List<MovieActor> MovieActors = new ArrayList<>();


    //CONSTRUCTOR

    public Actor(LocalDate birthdate,String name, String nationality) {
        this.birthdate = birthdate;
        this.name = name;
        this.nationality = nationality;
    }
    public Actor(int actorId, LocalDate birthdate, String name, String nationality) {
        this.actorId = actorId;
        this.birthdate = birthdate;
        this.name = name;
        this.nationality = nationality;
    }
    public Actor() {}



    //GETTERS AND  SETTERS
    public LocalDate getBirthdate() {
        return birthdate;
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    public int getActorId() {
        return actorId;
    }

    public void setActorId(int id) {
        this.actorId = id;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public List<MovieActor> getMovieActors() {
        return MovieActors;
    }

    public void setMovieActors(List<MovieActor> movieActors) {
        MovieActors = movieActors;
    }

    @Override
    public String toString() {
        return "Actor{" +
                "actorId=" + actorId +
                ", birthdate=" + birthdate +
                ", name='" + name + '\'' +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}

