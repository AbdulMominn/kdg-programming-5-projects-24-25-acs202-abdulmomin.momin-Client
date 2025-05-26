package be.kdg.programming5.movieinfoproject;

import be.kdg.programming5.movieinfoproject.domain.*;
import be.kdg.programming5.movieinfoproject.repositories.ActorRepository;
import be.kdg.programming5.movieinfoproject.repositories.DirectorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieRepository;
import be.kdg.programming5.movieinfoproject.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class TestHelper {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private DirectorRepository directorRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ActorRepository actorRepository;

    public Director createDirector(String name, LocalDate birthDate, int numberOfAwards) {
        var director = new Director(name, birthDate, numberOfAwards);
        directorRepository.save(director);
        return director;
    }

    public Actor createActor(LocalDate birthdate,String name, String nationality) {
        var actor = new Actor(birthdate,name,nationality);
        actorRepository.save(actor);
        return actor;
    }



    public User createUser(String email, String password, Role role) {
        var user = new User(email, password, role);
        userRepository.save(user);
        return user;
    }

    public Movie createMovie(double budget, Director director, int duration, Genre genre, LocalDate releaseDate, String title, User maintainer) {
        var movie = new Movie(budget, director, duration, genre, releaseDate, title);
        movie.setMaintainer(maintainer);
        movieRepository.save(movie);
        return movie;
    }


    public void cleanUp() {
        movieRepository.deleteAll();
        directorRepository.deleteAll();
        userRepository.deleteAll();
        actorRepository.deleteAll();
    }
}
