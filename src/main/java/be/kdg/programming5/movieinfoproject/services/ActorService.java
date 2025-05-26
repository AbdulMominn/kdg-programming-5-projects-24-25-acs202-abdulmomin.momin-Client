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
import java.util.Collections;
import java.util.List;

@Service
public class ActorService {

    //ATTRIBUTE
    private final ActorRepository actorRepository;
    private final MovieActorRepository movieActorRepository;


    //CONSTRUCTOR
    public ActorService(ActorRepository actorJPARepositoryInterface, MovieActorRepository movieActorRepository ) {
        this.actorRepository = actorJPARepositoryInterface;
        this.movieActorRepository= movieActorRepository;
    }

    //METHODS

    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }
    @Transactional
    public void addActorWithMovie(LocalDate birthdate, String name, String nationality) {
        Actor actor = new Actor();
        actor.setBirthdate(birthdate);
        actor.setName(name);
        actor.setNationality(nationality);

        Actor exisitingActor = actorRepository.findByNameAndBirthdate(name, birthdate);
//
//
//        if (exisitingActor != null) {
//            actor = exisitingActor;
//            if (!actor.getMovieActors().contains(movie.getMovieId())) {
//                actor.getMovieActors().add();
//            }
//        } else {
//            actor.setMovies(Collections.singletonList(movie));
//        }
//        System.out.println(movie+"SAVING THIS MOVIE");
        System.out.println(actor+"SAVING THIS");

        actorRepository.save(actor);
    }
    @Transactional
    public Actor getActorById(int id) {
        return actorRepository.getActorByActorId(id);
    }
    @Transactional
    public List<Actor> getActorsByName(String name) {
        return actorRepository.findActorsByName(name);
    }
    @Transactional
    public List<Actor> getActorsByNationality(String nationality) {
        return actorRepository.findActorByNationality(nationality);
    }

    @Transactional
    public List<Actor> getSearchActor(String search) {
        return actorRepository.findByNameContainsIgnoreCase(search);
    }
    @Transactional
    public void deleteActor(int id) {
        actorRepository.deleteActorByActorId(id);
    }
}
