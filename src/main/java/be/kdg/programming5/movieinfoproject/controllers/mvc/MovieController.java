package be.kdg.programming5.movieinfoproject.controllers.mvc;


import be.kdg.programming5.movieinfoproject.controllers.mvc.viewmodel.MovieViewModel;
import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.domain.Genre;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.Role;
import be.kdg.programming5.movieinfoproject.security.CustomUserDetails;
import be.kdg.programming5.movieinfoproject.services.DirectorService;
import be.kdg.programming5.movieinfoproject.services.MovieService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;


@Controller
public class MovieController {

    MovieService movieService;
    DirectorService directorService;

    private static final Logger logger = LoggerFactory.getLogger(MovieController.class);

    public MovieController(DirectorService directorService, MovieService movieService) {
        this.directorService = directorService;
        this.movieService = movieService;
    }


    @GetMapping("/movie/new")
    public String newMovie(Model model) {

        MovieViewModel movieViewModel = new MovieViewModel();
        movieViewModel.setDirector(new Director());
        model.addAttribute("movie", movieViewModel);
        model.addAttribute("genre", Genre.values());
        return "AddMovie";
    }


    @PostMapping("/movie/new")
    public String addMovies(@Valid @ModelAttribute("movie") MovieViewModel movieViewModel, BindingResult bindingResult, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (bindingResult.hasErrors()) {
            bindingResult.getAllErrors().forEach(error -> logger.error(error.toString()));
            return "AddMovie";
        }


        movieService.addMovie(movieViewModel.getBudget(), movieViewModel.getDirector(), movieViewModel.getDuration(), movieViewModel.getGenre(), movieViewModel.getReleaseDate(), movieViewModel.getTitle(), userDetails.getUserId());
        return "redirect:/movies";
    }



    @GetMapping("/movies")
    public String showMovies(Model model, @AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest request) {
        List<MovieViewModel> movieViewModels = movieService.getAllMovies().stream()
                .map(movie -> new MovieViewModel(
                        movie.getBudget(),
                        movie.getDirector(),
                        movie.getDuration(),
                        movie.getGenre(),
                        movie.getReleaseDate(),
                        movie.getTitle(),
                        userDetails != null && ( request.isUserInRole(Role.ADMIN.toString()) || movie.getMaintainer().getUserId() ==
                                userDetails.getUserId()),
                        movie.getMovieId()
                )).toList();
        model.addAttribute("movies", movieViewModels);
        return "ShowMovies";
    }

//    @PostMapping("/deleteMovie")
//    public String deleteMovie(@RequestParam("movieid") int movieid) {
//        movieService.deleteMovie(movieid);
//        System.out.println("Deleted movie: " + movieid);
//        return "redirect:/movies";
//    }

    @PostMapping("/SearchMovie")
    public String searchMovie(@RequestParam(required = false) String title,
                              @RequestParam(required = false) Genre genre, Model model) {
        if (title != null && !title.isEmpty()) {
            List<Movie> movies = movieService.getMoviesByTitle(title);
            System.out.println(movies);
            if (!movies.isEmpty()) {
                model.addAttribute("movieResult", movies);
                return "MovieSearch";
            }
            model.addAttribute("message", "No movies found with the title: " + title);
        } else if (genre != null) {
            List<Movie> movies = movieService.getMoviesByGenre(genre);
            if (!movies.isEmpty()) {
                model.addAttribute("movieResult", movies);
                return "MovieSearch";
            }
            model.addAttribute("message", "No movie found with the genre: " + genre);
        }
        return "MovieSearch";
    }

}

