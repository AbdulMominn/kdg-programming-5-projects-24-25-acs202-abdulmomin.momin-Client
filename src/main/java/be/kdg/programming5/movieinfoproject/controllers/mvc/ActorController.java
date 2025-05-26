package be.kdg.programming5.movieinfoproject.controllers.mvc;


import be.kdg.programming5.movieinfoproject.controllers.mvc.viewmodel.ActorViewModel;
import be.kdg.programming5.movieinfoproject.domain.Actor;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.MovieActor;
import be.kdg.programming5.movieinfoproject.services.ActorService;
import be.kdg.programming5.movieinfoproject.services.MovieActorService;
import be.kdg.programming5.movieinfoproject.services.MovieService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;


@Controller
public class ActorController {

    private final MovieActorService movieActorService;
    private final ActorService actorService;
    private final MovieService movieService;

    private static final Logger logger = LoggerFactory.getLogger(ActorController.class);

    public ActorController(ActorService actorService, MovieService movieService, MovieActorService movieActorService) {
        this.actorService = actorService;
        this.movieService = movieService;
        this.movieActorService = movieActorService;
    }

    @GetMapping("/actor/new")
    public String newActorForm(Model model) {
        model.addAttribute("actor", new ActorViewModel());
        model.addAttribute("movies", movieService.getAllMovies());
        return "AddActor";
    }


    @PostMapping("/actor/new")
    public String addActor(@Valid @ModelAttribute("actor") ActorViewModel actorViewModel, BindingResult bindingResult, Principal principal) {
        if (bindingResult.hasErrors()) {
            bindingResult.getAllErrors().forEach(error -> logger.error(error.toString()));
            return "AddActor";
        }

        int selectedMovie = actorViewModel.getMovieId();
        System.out.println(selectedMovie+"Selected movie!!");
        MovieActor movieActor = movieActorService.getMovieBytId(selectedMovie).get(0);

        System.out.println(movieActor + "controller wala");

//        Movie movie = movieService.getMovie(selectedMovie);
//        System.out.println("Diagonosis"+movie);


        actorService.addActorWithMovie(actorViewModel.getBirthdate(), actorViewModel.getName(), actorViewModel.getNationality());

        return "redirect:/actors";
    }


    @GetMapping("/actors")
    public String showActors(Model model) {
        model.addAttribute("actors", actorService.getAllActors());

        return "ShowActors";
    }

    @PostMapping("/deleteActor")
    public String deleteActor(@ModelAttribute("actorid") int actorid) {
        actorService.deleteActor(actorid);
        System.out.println("Deleted actor: " + actorid);
        return "redirect:/actors";
    }



    @PostMapping("/SearchActor")
    public String searchActor(@RequestParam(required = false) String name,
                              @RequestParam(required = false) String nationality, Model model) {
        if (name != null && !name.isEmpty()) {
            List<Actor> actors = actorService.getActorsByName(name);
            if (!actors.isEmpty()) {
                model.addAttribute("actors", actors);
                return "ActorSearch";
            }
            model.addAttribute("message", "No actors found with the name: " + name);
        } else if (nationality != null && !nationality.isEmpty()) {
            List<Actor> actors = actorService.getActorsByNationality(nationality);
            if (!actors.isEmpty()) {
                model.addAttribute("actors", actors);
                return "ActorSearch";
            }
            model.addAttribute("message", "No actors found with the nationality: " + nationality);
        }
        return "ActorSearch";
    }
}

