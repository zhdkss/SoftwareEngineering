package kz.midterm.spotifyCopy.mapper;

import kz.midterm.spotifyCopy.Entity.AlbumEntity;
import kz.midterm.spotifyCopy.dto.AlbumDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AlbumMapper {
    @Mapping(source = "name", target = "nameDto")
    AlbumDto toDto(AlbumEntity albumEntity);

    @Mapping(source = "nameDto", target = "name")
    AlbumEntity toEntity(AlbumDto albumDto);
}
