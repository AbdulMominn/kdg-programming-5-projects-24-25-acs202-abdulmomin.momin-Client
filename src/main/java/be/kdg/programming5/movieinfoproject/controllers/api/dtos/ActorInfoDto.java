package be.kdg.programming5.movieinfoproject.controllers.api.dtos;

import be.kdg.programming5.movieinfoproject.domain.Movie;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public record ActorInfoDto (
        int actorId,
        String name,
        LocalDate birthdate,
        String nationality
//        List<MovieInfoDto> movies
){}
