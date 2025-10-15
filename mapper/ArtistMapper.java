package kz.midterm.spotifyCopy.mapper;

import kz.midterm.spotifyCopy.Entity.ArtistEntity;
import kz.midterm.spotifyCopy.dto.ArtistDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ArtistMapper {
    @Mapping(source = "name", target = "nameDto")
    @Mapping(source = "country", target = "countryDto")
    ArtistDto toDto(ArtistEntity entity);

    @Mapping(source = "nameDto", target = "name")
    @Mapping(source = "countryDto", target = "country")
    ArtistEntity toEntity(ArtistDto dto);
}

