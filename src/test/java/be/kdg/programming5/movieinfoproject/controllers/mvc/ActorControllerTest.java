package be.kdg.programming5.movieinfoproject.controllers.mvc;

import be.kdg.programming5.movieinfoproject.TestHelper;
import be.kdg.programming5.movieinfoproject.domain.Genre;
import be.kdg.programming5.movieinfoproject.domain.Role;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.TestExecutionEvent;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ActorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestHelper testHelper;

    private int movieId;

    @BeforeEach
    void setup() {
        var director = testHelper.createDirector("Test Director", LocalDate.of(1935, 5, 5), 12);
        var maintainer = testHelper.createUser("testActorController@kdg.be", "test123", Role.ADMIN);
        var movie = testHelper.createMovie(1000000,  director, 120, Genre.ACTION, LocalDate.now(), "Movie1", maintainer);
        movieId = movie.getMovieId();
    }


    @Test
    @WithUserDetails(value = "testActorController@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldAddActorWithValidData() throws Exception {
        mockMvc.perform(post("/actor/new")
                        .param("name", "Leonardo DiCaprio")
                        .param("birthdate", "1974-11-11")
                        .param("nationality", "American")
                        .param("movieId", String.valueOf(movieId))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/actors"));
    }

    @Test
    @WithUserDetails(value = "testActorController@kdg.be", setupBefore = TestExecutionEvent.TEST_EXECUTION)
    void shouldShowAllActors() throws Exception {
        // Create an actor to ensure the list is not empty
        testHelper.createActor(LocalDate.of(1985, 5, 5), "Tom Hanks", "American");

        mockMvc.perform(get("/actors"))
                .andExpect(status().isOk())
                .andExpect(view().name("ShowActors"))
                .andExpect(model().attributeExists("actors"));
    }


    @AfterEach
    void cleanup() {
        testHelper.cleanUp();
    }
}

