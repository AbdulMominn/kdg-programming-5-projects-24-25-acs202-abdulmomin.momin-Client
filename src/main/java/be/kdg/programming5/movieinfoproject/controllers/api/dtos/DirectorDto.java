package be.kdg.programming5.movieinfoproject.controllers.api.dtos;

import java.time.LocalDate;

public record DirectorDto(
        int id,
        String name,
        LocalDate birthDate,
        int numberOfAwards
){}
