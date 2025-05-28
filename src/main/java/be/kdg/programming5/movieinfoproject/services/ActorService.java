package be.kdg.programming5.movieinfoproject.services;

import be.kdg.programming5.movieinfoproject.domain.Actor;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.MovieActor;
import be.kdg.programming5.movieinfoproject.repositories.ActorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieActorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ActorService {

    //ATTRIBUTE
    private final ActorRepository actorRepository;
    private final MovieActorRepository movieActorRepository;
    private final MovieRepository movieRepository;


    //CONSTRUCTOR

    public ActorService(ActorRepository actorRepository, MovieActorRepository movieActorRepository, MovieRepository movieRepository) {
        this.actorRepository = actorRepository;
        this.movieActorRepository = movieActorRepository;
        this.movieRepository = movieRepository;
    }


    //METHODS

    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }
    @Transactional
    public void addActorWithMovie(LocalDate birthdate, String name, String nationality, int movieId) {
        Actor actor = new Actor();
        Movie movie = movieRepository.findByMovieId(movieId);;

        var existing_actor = actorRepository.findByNameAndBirthdate(name, birthdate);
        if (existing_actor != null) {
            actor = existing_actor;
        }else {
            actor.setBirthdate(birthdate);
            actor.setName(name);
            actor.setNationality(nationality);
            actorRepository.save(actor);
        }

        MovieActor movieActor = new MovieActor();
        movieActor.setActor(actor);
        movieActor.setMovie(movie);
        movieActorRepository.save(movieActor);

        if (actor.getMovieActors() == null) {
            actor.setMovieActors(new ArrayList<>());
        }
        actor.getMovieActors().add(movieActor);


        System.out.println(movie+"SAVING THIS");
        System.out.println(actor+"SAVING THIS");
        System.out.println(movieActor+"SAVING THIS");
        System.out.println(actor.getMovieActors()+"Movie actors");


    }



    public Actor getActorByNameAndBirthDate(String name, LocalDate birthdate) {
        return actorRepository.findByNameAndBirthdate(name, birthdate);
    }


    @Transactional
    public Actor getActorById(int id) {
        return actorRepository.getActorByActorId(id);
    }
    @Transactional
    public List<Actor> getActorsByName(String name) {
        return actorRepository.getActorsByNameWithMovies(name);
    }
    @Transactional
    public List<Actor> getActorsByNationality(String nationality) {
        return actorRepository.getActorsByNationalityWIthMovieActors(nationality);
    }


    @Transactional
    public List<Actor> getSearchActor(String search) {
        return actorRepository.findByNameContainsIgnoreCase(search);
    }


    @Transactional
    public void deleteActor(int id) {
        actorRepository.deleteActorByActorId(id);
    }

    @Transactional
    public Actor getActorWithMovieActors(int id) {
        return actorRepository.findByIdWithMovieActorsAndMovies(id)
                .orElseThrow(() -> new RuntimeException("Actor not found"));
    }
}
