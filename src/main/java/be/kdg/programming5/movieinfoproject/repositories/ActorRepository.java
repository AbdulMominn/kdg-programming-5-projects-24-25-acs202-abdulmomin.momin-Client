package be.kdg.programming5.movieinfoproject.repositories;

import be.kdg.programming5.movieinfoproject.domain.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActorRepository  extends JpaRepository<Actor, Integer> {

    void deleteActorByActorId(int actorId);

    Actor findByNameAndBirthdate(String name, LocalDate birthdate);

    Actor getActorByActorId(int actorId);

    List<Actor> findActorsByName(String name);

    List<Actor> findActorByNationality(String nationality);

    List<Actor> findByNameContainsIgnoreCase(String name);
}
