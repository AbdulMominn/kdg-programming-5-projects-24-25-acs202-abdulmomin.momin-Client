package be.kdg.programming5.movieinfoproject.services;

import be.kdg.programming5.movieinfoproject.TestHelper;
import be.kdg.programming5.movieinfoproject.domain.*;
import be.kdg.programming5.movieinfoproject.repositories.DirectorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieRepository;
import be.kdg.programming5.movieinfoproject.repositories.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
public class MovieServiceTest {

    @Autowired
    private TestHelper testHelper;
    @Autowired
    private MovieService movieService;
    @Autowired
    private DirectorRepository directorRepository;
    @Autowired
    private MovieRepository movieRepository;

    @Test
    void shouldAddMovieWithNewDirector() {
        // Arrange
        // didnt use you test-helper as director will be saved and then it will bypass the condition that i used inside my add movie to check directors and existing directors
        var director = new Director("Quentin Tarantino", LocalDate.of(1963, 3, 27), 3);
        var user = testHelper.createUser("UserServiceTest@kdg.be", "123", Role.USER);
        var releaseDate = LocalDate.of(2013, 1, 16);

        // Act
        var created = movieService.addMovie(100000000, director, 165, Genre.ACTION, releaseDate, "Django", user.getUserId());

        // Assert
        assertNotNull(created);
        assertEquals("Django", created.getTitle());
        assertEquals("Quentin Tarantino", created.getDirector().getName());
        assertEquals(user.getUserId(), created.getMaintainer().getUserId());
    }


    @Test
    void shouldDeleteMovieAndAlsoDeleteDirectorIfUnused() {
        // Arrange
        var director = testHelper.createDirector("Solo", LocalDate.of(1960, 1, 1), 1);
        var user = testHelper.createUser("UserServiceTest2@kdg.be", "123", Role.USER);
        var movie = testHelper.createMovie(10000, director, 100, Genre.DRAMA, LocalDate.now(), "Gone", user);

        // Act
        movieService.deleteMovie(movie.getMovieId());

        // Assert
        assertFalse(movieRepository.findById(movie.getMovieId()).isPresent());
        assertFalse(directorRepository.findById(director.getId()).isPresent());
    }

    @ParameterizedTest
    @ValueSource(strings = {"INCEPTION", "inception", "Inception", "cept"})
    void shouldSearchMoviesByTitleCaseInsensitive(String query) {
        // Arrange
        var director = testHelper.createDirector("Christopher Nolan", LocalDate.of(1970, 7, 30), 8);
        var user = testHelper.createUser("UserServiceTest3@kdg.be", "123", Role.USER);

        var movie1 = testHelper.createMovie(160000000, director, 148, Genre.ACTION, LocalDate.of(2010, 7, 16), "Inception",user);
        var movie2 = testHelper.createMovie(100000000, director, 120, Genre.COMEDY, LocalDate.of(2000, 5, 20), "Memento",user);


        // Act
        var result = movieService.getSearchedMovies(query);

        // Assert
        assertEquals(1, result.size());
        assertEquals("Inception", result.get(0).getTitle());
    }


    @AfterEach
    void cleanUp() {
        testHelper.cleanUp();
    }

}
