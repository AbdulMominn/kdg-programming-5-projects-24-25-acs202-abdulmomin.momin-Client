package be.kdg.programming5.movieinfoproject.controllers.api.dtos;

import be.kdg.programming5.movieinfoproject.domain.Actor;
import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.domain.Genre;
import be.kdg.programming5.movieinfoproject.domain.Movie;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public record MovieInfoDto (
    int movieId,
    int duration,
    double budget,
    String title,
    LocalDate releaseDate,
    Genre genre,
//    List<ActorInfoDto> actors,
    DirectorDto director,
    int maintainer_id
){}

