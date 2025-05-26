package be.kdg.programming5.movieinfoproject.controllers.api.dtos;

import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record UpdateMovieDto(
        @Positive
        double budget,
        LocalDate releaseDate,
        @Positive
        int numberOfAwards
) {}
