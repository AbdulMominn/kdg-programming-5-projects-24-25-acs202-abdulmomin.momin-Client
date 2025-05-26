package be.kdg.programming5.movieinfoproject.repositories;


import be.kdg.programming5.movieinfoproject.TestHelper;
import be.kdg.programming5.movieinfoproject.domain.*;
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
public class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private TestHelper testHelper;


    @Test
    void shouldFindByIdWithDirectorAndMaintainer() {
        // Arrange
        var director = testHelper.createDirector("Christopher Nolan", LocalDate.of(1970, 7, 30), 8);
        var maintainer = testHelper.createUser("userTest@example.com", "123", Role.USER);
        var createdMovie = testHelper.createMovie(
                160000000,
                director,
                148,
                Genre.DOCUMENTARY,
                LocalDate.of(2010, 7, 16),
                "Inception",
                maintainer
        );


        // Act
        Movie retrieved = movieRepository.findByIdWithDirectorAndMaintainer(createdMovie.getMovieId());

        // Assert
        assertNotNull(retrieved);
        assertEquals("Inception", retrieved.getTitle());
        assertEquals(LocalDate.of(2010, 7, 16), retrieved.getReleaseDate());
        assertEquals(Genre.DOCUMENTARY , retrieved.getGenre());
        assertEquals(160000000, retrieved.getBudget());
        assertEquals(148, retrieved.getDuration());
        assertEquals("Christopher Nolan", retrieved.getDirector().getName());
        assertEquals(LocalDate.of(1970, 7, 30), retrieved.getDirector().getBirthDate());
        assertEquals(8, retrieved.getDirector().getNumberOfAwards());
        assertEquals("userTest@example.com", retrieved.getMaintainer().getEmail());
        assertEquals("123", retrieved.getMaintainer().getPassword());
        assertEquals(Role.USER, retrieved.getMaintainer().getRole());

    }

    @Test
    void shouldDeleteMovieById() {
        // Arrange
        var director = testHelper.createDirector("Quentin Tarantino", LocalDate.of(1963, 3, 27), 10);

        var maintainer = testHelper.createUser("deleteTest@example.com", "123", Role.USER);

        var savedMovie = testHelper.createMovie(
                100000000,
                director,
                154,
                Genre.ACTION,
                LocalDate.of(1994, 10, 14),
                "Pulp Fiction",
                maintainer
        );
        int movieId = savedMovie.getMovieId();

        // Act
        movieRepository.deleteByMovieId(movieId);

        // Assert
        assertFalse(movieRepository.findById(movieId).isPresent());
    }

//    @Test
//    void shouldFailWhenSavingMovieWithNullTitle() {
//        // Arrange
//        var director = new Director("Stanley Kubrick", LocalDate.of(1928, 7, 26), 4);
//        directorRepository.save(director);
//
//        // Act
//        var maintainer = new User("nullUserTest@example.com", "123", Role.USER, 20015);
//        userRepository.save(maintainer);
//
//        var movie = new Movie(
//                50000000,
//                director,
//                120,
//                Genre.DRAMA,
//                LocalDate.of(1968, 4, 3),
//                null // null title
//        );
//        movie.setMaintainer(maintainer);
//
//        assertThrows(DataIntegrityViolationException.class, () -> movieRepository.save(movie));
//    }



    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }


}
