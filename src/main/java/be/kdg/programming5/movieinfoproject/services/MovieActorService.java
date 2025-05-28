package be.kdg.programming5.movieinfoproject.services;

import be.kdg.programming5.movieinfoproject.domain.Actor;
import be.kdg.programming5.movieinfoproject.domain.MovieActor;
import be.kdg.programming5.movieinfoproject.repositories.MovieActorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieActorService {
    MovieActorRepository movieActorRepository;

    public MovieActorService(MovieActorRepository movieActorRepository) {
        this.movieActorRepository = movieActorRepository;
    }

    public MovieActor getMovieActor(Actor actor) {
        return movieActorRepository.findAllByActor(actor);
    }

    @Transactional
    public List<MovieActor> getMovieById(int id) {
        List<MovieActor> movieActors = movieActorRepository.findMovieActorByMovie_MovieId(id);
        System.out.println(movieActors + "SERVICE WALA");
        return movieActors;
    }


}
