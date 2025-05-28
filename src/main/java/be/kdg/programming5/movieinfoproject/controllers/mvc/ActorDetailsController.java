package be.kdg.programming5.movieinfoproject.controllers.mvc;


import be.kdg.programming5.movieinfoproject.domain.Actor;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.MovieActor;
import be.kdg.programming5.movieinfoproject.services.ActorService;
import be.kdg.programming5.movieinfoproject.services.MovieActorService;
import be.kdg.programming5.movieinfoproject.services.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ActorDetailsController {

    private final MovieActorService movieActorService;
    MovieService movieService;
    ActorService actorService;

    public ActorDetailsController(ActorService actorService, MovieService movieService, MovieActorService movieActorService) {
        this.actorService = actorService;
        this.movieService = movieService;
        this.movieActorService = movieActorService;
    }



    @GetMapping("/actorDetails/{actorId}")
    public String showActor(@PathVariable int actorId, Model model) {
        Actor actor = actorService.getActorWithMovieActors(actorId);
        List<MovieActor> movieActors = actor.getMovieActors();
        model.addAttribute("actorDetails", actor);
        model.addAttribute("movies_actors", movieActors);
        return "ActorDetails";
    }
}
