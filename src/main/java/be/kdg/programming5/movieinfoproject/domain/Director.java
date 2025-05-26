package be.kdg.programming5.movieinfoproject.domain;


import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "directors")
public class Director {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String name;
    @Column(name = "birthdate")
    LocalDate birthDate;

    @Column(name = "numberofawards")
    int numberOfAwards;

    @OneToMany(mappedBy = "director")
    @OnDelete(action = OnDeleteAction.CASCADE)
    List<Movie> movies = new ArrayList<>();


    public Director(LocalDate birthDate, int id, String name, int numberOfAwards) {
        this.birthDate = birthDate;
        this.id = id;
        this.name = name;
        this.numberOfAwards = numberOfAwards;
    }
    public Director(String name, LocalDate birthDate, int numberOfAwards) {
        this.name = name;
        this.birthDate = birthDate;
        this.numberOfAwards = numberOfAwards;
    }

    public Director() {
    }

    public void addMovie(Movie movie) {
        this.movies.add(movie);
        movie.setDirector(this);
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfAwards() {
        return numberOfAwards;
    }

    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }
    public List<Movie> getMovies() {
        return movies;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumberOfAwards(int numberOfAwards) {
        this.numberOfAwards = numberOfAwards;
    }

    @Override
    public String toString() {
        return "Director{" +
                "birthDate=" + birthDate +
                ", name='" + name + '\'' +
                ", numberOfAwards=" + numberOfAwards +
                '}';
    }
}
