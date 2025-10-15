package kz.midterm.spotifyCopy.service;

import kz.midterm.spotifyCopy.Entity.AlbumEntity;
import kz.midterm.spotifyCopy.dto.AlbumDto;

import java.util.List;

public interface AlbumService {
    List<AlbumEntity> getAll();
    void addAlbum(AlbumDto albumDto);
    void updateAlbum(Long id, AlbumEntity album);
}
