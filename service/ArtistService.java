package kz.midterm.spotifyCopy.service;

import kz.midterm.spotifyCopy.Entity.ArtistEntity;
import kz.midterm.spotifyCopy.dto.ArtistDto;

import java.util.List;

public interface ArtistService {
    List<ArtistEntity> getAll();
    void addArtist(ArtistDto artistDto);
    ArtistDto updateArtist(Long id, ArtistDto artistDto);

}
