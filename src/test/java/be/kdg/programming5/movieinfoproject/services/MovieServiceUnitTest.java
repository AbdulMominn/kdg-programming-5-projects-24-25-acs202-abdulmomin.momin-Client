package be.kdg.programming5.movieinfoproject.services;

import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.domain.Genre;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.User;
import be.kdg.programming5.movieinfoproject.repositories.ActorRepository;
import be.kdg.programming5.movieinfoproject.repositories.DirectorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieRepository;
import be.kdg.programming5.movieinfoproject.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;


@SpringBootTest
@ActiveProfiles("test")
public class MovieServiceUnitTest {

    @Autowired
    private MovieService movieService;

    @MockitoBean
    private MovieRepository movieRepository;

    @MockitoBean
    private DirectorRepository directorRepository;

    @MockitoBean
    private ActorRepository actorRepository;

    @MockitoBean
    private UserRepository userRepository;


    @BeforeEach
    void setup() {
        movieRepository = mock(MovieRepository.class);
        directorRepository = mock(DirectorRepository.class);
        actorRepository = mock(ActorRepository.class);
        userRepository = mock(UserRepository.class);

        movieService = new MovieService(actorRepository, movieRepository, directorRepository, userRepository);
    }

    // Test 1: addMovie happy path (director does not exist, user exists)
    @Test
    void addMovieShouldSaveNewDirectorAndMovieWhenDirectorNotExist() {
        // Arrange
        var director = new Director("New Director", LocalDate.of(1970, 1, 1), 0);
        var savedDirector = new Director("New Director", LocalDate.of(1970, 1, 1), 0);
        savedDirector.setId(10); // simulate DB generated ID

        given(directorRepository.findByNameAndBirthDate(director.getName(), director.getBirthDate()))
                .willReturn(null);
        given(directorRepository.save(any(Director.class)))
                .willReturn(savedDirector);

        var user = new User();
        given(userRepository.findById(1)).willReturn(Optional.of(user));

        ArgumentCaptor<Movie> movieCaptor = ArgumentCaptor.forClass(Movie.class);
        given(movieRepository.save(movieCaptor.capture()))
                .willAnswer(invocation -> invocation.getArgument(0));

        // Act
        var result = movieService.addMovie(
                1000000.0,
                director,
                120,
                Genre.ACTION,
                LocalDate.of(2025, 5, 20),
                "Test Movie",
                1
        );

        // Assert
        assertNotNull(result);
        assertEquals("Test Movie", result.getTitle());
        assertEquals(1000000.0, result.getBudget());
        assertEquals(savedDirector.getName(), result.getDirector().getName());

        verify(directorRepository).save(any(Director.class));
        verify(movieRepository).save(any(Movie.class));
    }

    // Test 2: addMovie uses existing director if found
    @Test
    void addMovieShouldUseExistingDirectorIfFound() {
        // Arrange
        var existingDirector = new Director("Existing Director", LocalDate.of(1960, 6, 15), 5);
        existingDirector.setId(42);

        given(directorRepository.findByNameAndBirthDate(existingDirector.getName(), existingDirector.getBirthDate()))
                .willReturn(existingDirector);

        var user = new User();
        given(userRepository.findById(1)).willReturn(Optional.of(user));

        ArgumentCaptor<Movie> movieCaptor = ArgumentCaptor.forClass(Movie.class);
        given(movieRepository.save(movieCaptor.capture()))
                .willAnswer(invocation -> invocation.getArgument(0));

        // Act
        var result = movieService.addMovie(
                5000000.0,
                existingDirector,
                110,
                Genre.DRAMA,
                LocalDate.of(2024, 11, 11),
                "Existing Movie",
                1
        );

        // Assert
        assertNotNull(result);
        assertEquals("Existing Movie", result.getTitle());
        assertEquals(existingDirector.getName(), result.getDirector().getName());

        verify(directorRepository, never()).save(existingDirector); // should use existing
        verify(movieRepository).save(any(Movie.class));
    }


    // Test 3: changeMovieInfo returns false when movie not found
    @Test
    void changeMovieInfoShouldReturnFalseWhenMovieNotFound() {
        // Arrange
        int movieId = 123;
        given(movieRepository.findByIdWithDirectorAndMaintainer(movieId)).willReturn(null);

        // Act
        boolean result = movieService.changeMovieInfo(movieId, 5000, LocalDate.now(), 3);

        // Assert
        assertFalse(result);
        verify(movieRepository, never()).save(any());
        verify(directorRepository, never()).save(any());
    }

    // Test 4: changeMovieInfo updates movie info and returns true
    @Test
    void changeMovieInfoShouldUpdateMovieAndReturnTrue() {
        // Arrange
        int movieId = 123;
        Director director = new Director("Spielberg", LocalDate.of(1946, 12, 18), 5);
        Movie movie = new Movie(1000, director, 120, Genre.ACTION, LocalDate.of(2020, 1, 1), "Jaws");
        given(movieRepository.findByIdWithDirectorAndMaintainer(movieId)).willReturn(movie);

        // Act
        boolean result = movieService.changeMovieInfo(movieId, 5000, LocalDate.of(2024, 5, 1), 10);

        // Assert
        assertTrue(result);
        assertEquals(5000, movie.getBudget());
        assertEquals(LocalDate.of(2024, 5, 1), movie.getReleaseDate());
        assertEquals(10, director.getNumberOfAwards());

        verify(directorRepository).save(director);
        verify(movieRepository).save(movie);
    }
}
