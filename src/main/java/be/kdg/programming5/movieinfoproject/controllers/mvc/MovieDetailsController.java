package be.kdg.programming5.movieinfoproject.controllers.mvc;


import be.kdg.programming5.movieinfoproject.controllers.mvc.viewmodel.MovieViewModel;
import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.Role;
import be.kdg.programming5.movieinfoproject.security.CustomUserDetails;
import be.kdg.programming5.movieinfoproject.services.DirectorService;
import be.kdg.programming5.movieinfoproject.services.MovieService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class MovieDetailsController {
    MovieService movieService;
    DirectorService directorService;


    public MovieDetailsController(DirectorService directorService, MovieService movieService) {
        this.directorService = directorService;
        this.movieService = movieService;
    }


    @GetMapping("/movieDetails/{id}")
    public String movieDetails(@PathVariable int id , Model model, @AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest request) {
        Movie movie = movieService.getMovie(id);
        MovieViewModel movieViewModel = new MovieViewModel(
                movie.getBudget(),
                movie.getDirector(),
                movie.getDuration(),
                movie.getGenre(),
                movie.getReleaseDate(),
                movie.getTitle(),
                userDetails != null && (request.isUserInRole(Role.ADMIN.toString()) || movie.getMaintainer().getUserId() ==
                        userDetails.getUserId()),
                movie.getMovieId()
        );

        model.addAttribute("movieDetail", movieViewModel);
        return "MovieDetails";
    }
}
