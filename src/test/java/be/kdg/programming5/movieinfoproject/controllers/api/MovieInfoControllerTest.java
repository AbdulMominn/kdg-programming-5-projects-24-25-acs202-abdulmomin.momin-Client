package be.kdg.programming5.movieinfoproject.controllers.api;

import be.kdg.programming5.movieinfoproject.TestHelper;
import be.kdg.programming5.movieinfoproject.domain.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
public class MovieInfoControllerTest {
        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private TestHelper testHelper;

        private User user;
        private User maintainer;
        private User otherUser;
        private User admin;

        @BeforeEach
        void setUp() {
            user = testHelper.createUser("testController@kdg.be", "123", Role.USER);
            maintainer = testHelper.createUser("maintainer@kdg.be", "123", Role.USER);
            otherUser = testHelper.createUser("other@kdg.be", "123", Role.USER);
            admin = testHelper.createUser("admin@kdg.be", "123", Role.ADMIN);

        }

        @Test
        void shouldReturnNotFoundIfMovieDoesNotExist() throws Exception {
            mockMvc.perform(get("/api/movies-info/{movieId}", 999)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound());
        }

        @Test
        void shouldReturnOkIfMovieExists() throws Exception {
            // Arrange
            var director = testHelper.createDirector("Nolan", LocalDate.of(1970, 7, 30), 5);
            var movie = testHelper.createMovie(150000000,director, 123, Genre.DOCUMENTARY,LocalDate.of(2014, 11, 7), "Interstellar", user);

            // Act
            mockMvc.perform(get("/api/movies-info/{movieId}", movie.getMovieId())
                            .accept(MediaType.APPLICATION_JSON))
                    // Assert
                    .andDo(print())
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.movieId").value(movie.getMovieId()))
                    .andExpect(jsonPath("$.title").value("Interstellar"))
                    .andExpect(jsonPath("$.budget").value(150000000));
        }

        @Test
        @WithUserDetails(value = "testController@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
        void shouldReturnCreatedWhenPostingNewMovie() throws Exception {
            // Arrange
            var director = testHelper.createDirector("New Director", LocalDate.of(1980, 5, 10), 2);

            String payload = """
            {
                "title": "Tenet",
                "budget": 200000000,
                "duration": 150,
                "genre": "ACTION",
                "releaseDate": "2020-08-26",
                "director": {
                    "name": "New Director",
                    "birthDate": "1980-05-10",
                    "numberOfAwards": 2
                }
            }
        """;

            // Act
            mockMvc.perform(post("/api/movies-info")
                            .with(csrf())
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(payload))
                    // Assert
                    .andDo(print())
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.title").value("Tenet"));
        }


    @Test
    @WithUserDetails(value = "maintainer@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldAllowMaintainerToUpdateOwnMovie() throws Exception {
        var director = testHelper.createDirector("Test Director", LocalDate.of(1970, 1, 1), 3);
        var movie = testHelper.createMovie(100.0, director, 120, Genre.DRAMA, LocalDate.of(2020, 1, 1), "Test Movie", maintainer);

        mockMvc.perform(patch("/api/movies-info/{id}", movie.getMovieId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "budget": 150.0,
                                    "releaseDate": "2023-05-01",
                                    "numberOfAwards": 5
                                }
                                """)
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithUserDetails(value = "maintainer@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldAllowMaintainerToDeleteOwnMovie() throws Exception {
        var director = testHelper.createDirector("Test Director", LocalDate.of(1970, 1, 1), 3);
        var movie = testHelper.createMovie(100.0, director, 120, Genre.DRAMA, LocalDate.of(2020, 1, 1), "Test Movie", maintainer);

        mockMvc.perform(delete("/api/movies-info/{id}", movie.getMovieId())
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithUserDetails(value = "other@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldForbidNonMaintainerFromDeletingMovie() throws Exception {
        var director = testHelper.createDirector("Test Director", LocalDate.of(1970, 1, 1), 3);
        var movie = testHelper.createMovie(100.0, director, 120, Genre.DRAMA, LocalDate.of(2020, 1, 1), "Test Movie", maintainer);

        mockMvc.perform(delete("/api/movies-info/{id}", movie.getMovieId())
                        .with(csrf()))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithUserDetails(value = "admin@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldAllowAdminToDeleteAnyMovie() throws Exception {
        var director = testHelper.createDirector("Test Director", LocalDate.of(1970, 1, 1), 3);
        var movie = testHelper.createMovie(100.0, director, 120, Genre.DRAMA, LocalDate.of(2020, 1, 1), "Test Movie", maintainer);

        mockMvc.perform(delete("/api/movies-info/{id}", movie.getMovieId())
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }





    @AfterEach
        void cleanUp() {
            testHelper.cleanUp();
        }
}
