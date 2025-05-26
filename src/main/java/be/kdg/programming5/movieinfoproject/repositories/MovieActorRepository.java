package be.kdg.programming5.movieinfoproject.repositories;

import be.kdg.programming5.movieinfoproject.domain.Actor;
import be.kdg.programming5.movieinfoproject.domain.MovieActor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieActorRepository extends JpaRepository<MovieActor, Integer> {

    List<MovieActor> findMovieActorByMovie_MovieId(int movieId);

    MovieActor findAllByActor(Actor actor);
}
// EVRYTHING IS WORKING NOW I HAVE TO LINK MOVIEACTORS TO ACTOR IN CONTROLLER
//SO TAHT A LINK IS MADE BETWEEN MOVIE AND ACTOR