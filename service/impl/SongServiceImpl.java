package kz.midterm.spotifyCopy.service.impl;

import kz.midterm.spotifyCopy.Entity.SongEntity;
import kz.midterm.spotifyCopy.dto.SongDto;
import kz.midterm.spotifyCopy.mapper.SongMapper;
import kz.midterm.spotifyCopy.repository.SongRepository;
import kz.midterm.spotifyCopy.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class SongServiceImpl implements SongService {
    private final SongRepository songRepository;
    private final SongMapper songMapper;

    @Override
    public List<SongDto> getAll() {
        return songMapper.toDtoList(songRepository.findAll());
    }

    @Override
    public SongDto getById(Long id) {
        return songMapper.toDto(songRepository.findById(id).orElse(null));

    }

    @Override
    public SongDto addSong(SongDto songDto) {
        SongEntity saved = songRepository.save(songMapper.toEntity(songDto));
        return songMapper.toDto(saved);
    }

    @Override
    public SongDto updateSong(Long id, SongDto songDto) {
        SongEntity existingSong = songRepository.findById(id).orElse(null);
        SongEntity updated = songMapper.toEntity(songDto);

        existingSong.setTitle(updated.getTitle());
        existingSong.setSongDescription(updated.getSongDescription());
        existingSong.setDuration(updated.getDuration());
        existingSong.setAlbumEntity(updated.getAlbumEntity());
        existingSong.setArtistEntities(updated.getArtistEntities());

        SongEntity saved = songRepository.save(existingSong);
        return songMapper.toDto(saved);
    }

    @Override
    public boolean deleteItem(Long id) {
        if (!songRepository.existsById(id)){
            return false;
        }
        return true;
    }
}
