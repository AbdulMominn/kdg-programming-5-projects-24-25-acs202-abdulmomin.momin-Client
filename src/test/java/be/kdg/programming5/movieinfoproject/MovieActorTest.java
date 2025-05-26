package be.kdg.programming5.movieinfoproject;


import be.kdg.programming5.movieinfoproject.domain.*;
import be.kdg.programming5.movieinfoproject.repositories.DirectorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieRepository;
import be.kdg.programming5.movieinfoproject.repositories.ActorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieActorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest  // Loads only JPA-related components (good for testing repositories)
public class MovieActorTest {

    @Autowired
    private MovieActorRepository movieActorRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ActorRepository actorRepository;
    @Autowired
    private DirectorRepository directorRepository;

    private Movie movie;
    private Actor actor;
    private Director director;

    @BeforeEach
    void setUp() {
        // Create and save a Director
        director = new Director("Christopher Nolan", LocalDate.of(1970, 7, 30), 5);
        director = directorRepository.save(director);

        // Create and save a Movie using your constructor
        movie = new Movie(160000000, director, 148, Genre.ACTION, LocalDate.of(2010, 7, 16), "Inception");
        movie = movieRepository.save(movie);

        // Create and save an Actor using your constructor
        actor = new Actor(LocalDate.of(1974, 11, 11), "Leonardo DiCaprio", "American");
        actor = actorRepository.save(actor);
    }

    @Test
    void testSaveMovieActor() {
        // Create and save MovieActor
        MovieActor movieActor = new MovieActor();
        movieActor.setMovie(movie);
        movieActor.setActor(actor);
        movieActor.setRole("Main Character");

        movieActor = movieActorRepository.save(movieActor);

        // Assertions
        assertThat(movieActor.getId()).isNotNull();  // ID should be auto-generated
        assertThat(movieActor.getMovie().getTitle()).isEqualTo("Inception");
        assertThat(movieActor.getActor().getName()).isEqualTo("Leonardo DiCaprio");
        assertThat(movieActor.getRole()).isEqualTo("Main Character");
    }
}
