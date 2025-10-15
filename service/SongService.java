package kz.midterm.spotifyCopy.service;

import kz.midterm.spotifyCopy.dto.SongDto;

import java.util.List;

public interface SongService {
    List<SongDto> getAll();
    SongDto getById(Long id);
    SongDto addSong(SongDto songDto);
    SongDto updateSong(Long id, SongDto songDto);
    boolean deleteItem(Long id);
}
