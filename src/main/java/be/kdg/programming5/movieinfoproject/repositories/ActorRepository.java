package be.kdg.programming5.movieinfoproject.repositories;

import be.kdg.programming5.movieinfoproject.domain.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ActorRepository  extends JpaRepository<Actor, Integer> {

    void deleteActorByActorId(int actorId);

    Actor findByNameAndBirthdate(String name, LocalDate birthdate);

    Actor getActorByActorId(int actorId);

    @Query("""
    SELECT a FROM Actor a
    LEFT JOIN FETCH a.MovieActors ma
    LEFT JOIN FETCH ma.movie
    LEFT JOIN FETCH ma.actor
    WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))
    """)
    List<Actor> getActorsByNameWithMovies(@Param("name") String name);
    @Query("""
    SELECT a FROM Actor a
    LEFT JOIN FETCH a.MovieActors ma
    LEFT JOIN FETCH ma.movie
    LEFT JOIN FETCH ma.actor
    WHERE LOWER(a.nationality) = lower(:nationality)
    """)
    List<Actor> getActorsByNationalityWIthMovieActors(String nationality);


    List<Actor> findByNameContainsIgnoreCase(String name);

    @Query("""
    SELECT a FROM Actor a
    LEFT JOIN FETCH a.MovieActors ma
    LEFT JOIN FETCH ma.movie
    LEFT JOIN FETCH ma.actor
    WHERE a.actorId = :id
    """)
    Optional<Actor> findByIdWithMovieActorsAndMovies(@Param("id") int id);

}
