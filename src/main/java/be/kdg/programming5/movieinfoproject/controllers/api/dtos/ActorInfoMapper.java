package be.kdg.programming5.movieinfoproject.controllers.api.dtos;

import be.kdg.programming5.movieinfoproject.domain.Actor;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ActorInfoMapper {
    ActorInfoDto toActorInfoMapper(Actor actor);
    List<ActorInfoDto> toActorInfoMapperList(List<Actor> actors);
}

