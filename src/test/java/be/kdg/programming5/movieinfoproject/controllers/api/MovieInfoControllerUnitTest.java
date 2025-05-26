package be.kdg.programming5.movieinfoproject.controllers.api;

import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.Role;
import be.kdg.programming5.movieinfoproject.security.CustomUserDetails;
import be.kdg.programming5.movieinfoproject.services.MovieService;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class MovieInfoControllerUnitTest {

    @Autowired
    private MoviesController moviesController;

    @MockitoBean
    private MovieService movieService;

    @Test
    void deleteShouldReturnNotFoundIfMovieDoesNotExist() {
        // Arrange
        given(movieService.getMovie(123)).willReturn(null);

        // Act
        var response = moviesController.deleteMovie(123, null, null);

        // Assert
        assertEquals(HttpStatusCode.valueOf(404), response.getStatusCode());
    }

    @Test
    void deleteShouldBeAllowedIfAdmin() {
        // Arrange
        given(movieService.getMovie(123)).willReturn(new Movie());

        var request = mock(HttpServletRequest.class);
        given(request.isUserInRole(Role.ADMIN.toString())).willReturn(true);

        // Act
        var response = moviesController.deleteMovie(123, null, request);

        // Assert
        assertEquals(HttpStatusCode.valueOf(204), response.getStatusCode());
        verify(movieService).deleteMovie(123);
    }

    @Test
    void deleteShouldBeAllowedIfMaintainer() {
        // Arrange
        given(movieService.getMovie(123)).willReturn(new Movie());

        var user = mock(CustomUserDetails.class);
        given(user.getUserId()).willReturn(99);

        var request = mock(HttpServletRequest.class);
        given(request.isUserInRole(Role.ADMIN.toString())).willReturn(false);

        given(movieService.isUserMovieMaintainer(123, 99)).willReturn(true);

        // Act
        var response = moviesController.deleteMovie(123, user, request);

        // Assert
        assertEquals(HttpStatusCode.valueOf(204), response.getStatusCode());
        verify(movieService).deleteMovie(123);
    }

    @Test
    void deleteShouldNotBeAllowedIfNotMaintainerAndNotAdmin() {
        // Arrange
        given(movieService.getMovie(123)).willReturn(new Movie());

        var user = mock(CustomUserDetails.class);
        given(user.getUserId()).willReturn(99);

        var request = mock(HttpServletRequest.class);
        given(request.isUserInRole(Role.ADMIN.toString())).willReturn(false);
        given(movieService.isUserMovieMaintainer(123, 99)).willReturn(false);

        // Act
        var response = moviesController.deleteMovie(123, user, request);

        // Assert
        assertEquals(HttpStatusCode.valueOf(403), response.getStatusCode());
        verify(movieService, never()).deleteMovie(123);
    }
}
