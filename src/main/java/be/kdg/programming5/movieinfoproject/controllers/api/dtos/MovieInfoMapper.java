package be.kdg.programming5.movieinfoproject.controllers.api.dtos;

import be.kdg.programming5.movieinfoproject.domain.Movie;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MovieInfoMapper {
    @Mapping(source = "maintainer.userId", target = "maintainer_id")
    MovieInfoDto toMovieInfoDto(Movie movie);
    List<MovieInfoDto> toMovieInfoDtoList(List<Movie> movies);
}
