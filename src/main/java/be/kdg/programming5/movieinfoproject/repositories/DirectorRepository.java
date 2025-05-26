package be.kdg.programming5.movieinfoproject.repositories;

import be.kdg.programming5.movieinfoproject.domain.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface DirectorRepository extends JpaRepository<Director, Integer> {

    void deleteDirectorById(int id);

    Director findByNameAndBirthDate(String name, LocalDate birthDate);

    Director findDirectorById(int id);

}
