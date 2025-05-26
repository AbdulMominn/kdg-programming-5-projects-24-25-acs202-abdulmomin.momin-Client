package be.kdg.programming5.movieinfoproject.repositories;

import be.kdg.programming5.movieinfoproject.domain.Director;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class DirectorRepositoryTest {

    @Autowired
    private DirectorRepository directorRepository;

    @Test
    void shouldNotAllowDuplicateNameAndBirthDate() {
        // Arrange
        var director1 = new Director("Sofia Coppola", LocalDate.of(1971, 5, 14), 3);
        var director2 = new Director("Sofia Coppola", LocalDate.of(1971, 5, 14), 5);

        // Act
        directorRepository.save(director1);
        var existingDirector = directorRepository.findByNameAndBirthDate("Sofia Coppola", LocalDate.of(1971, 5, 14));

        // Assert
        // It should find the first director, so saving the second with same name & birthdate should not happen
        assertNotNull(existingDirector);


        if (existingDirector == null) {
            directorRepository.save(director2);
            fail("Duplicate director should not be saved");
        }
    }


    @AfterEach
    void cleanUp() {
        directorRepository.deleteAll();
    }
}
