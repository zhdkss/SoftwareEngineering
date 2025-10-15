package kz.midterm.spotifyCopy.mapper;

import kz.midterm.spotifyCopy.Entity.SongEntity;
import kz.midterm.spotifyCopy.dto.AlbumDto;
import kz.midterm.spotifyCopy.dto.ArtistDto;
import kz.midterm.spotifyCopy.dto.SongDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AlbumMapper.class, ArtistMapper.class})
public interface SongMapper {

    // Entity -> DTO
    @Mapping(source = "title", target = "titleDto")
    @Mapping(source = "duration", target = "durationDto")
    @Mapping(source = "songDescription", target = "songDescription")
    @Mapping(source = "albumEntity", target = "albumDto")
    @Mapping(source = "artistEntities", target = "artistDto")
    SongDto toDto(SongEntity songEntity);

    // DTO -> Entity
    @Mapping(source = "titleDto", target = "title")
    @Mapping(source = "durationDto", target = "duration")
    @Mapping(source = "songDescription", target = "songDescription")
    @Mapping(source = "albumDto", target = "albumEntity")
    @Mapping(source = "artistDto", target = "artistEntities")
    SongEntity toEntity(SongDto songDto);

    List<SongDto> toDtoList(List<SongEntity> songEntityList);
}
