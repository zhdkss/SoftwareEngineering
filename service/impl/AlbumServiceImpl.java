package kz.midterm.spotifyCopy.service.impl;

import kz.midterm.spotifyCopy.Entity.AlbumEntity;
import kz.midterm.spotifyCopy.dto.AlbumDto;
import kz.midterm.spotifyCopy.mapper.AlbumMapper;
import kz.midterm.spotifyCopy.repository.AlbumRepository;
import kz.midterm.spotifyCopy.service.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlbumServiceImpl implements AlbumService {

    private final AlbumRepository albumRepository;
    private final AlbumMapper albumMapper;

    @Override
    public List<AlbumEntity> getAll() {
        return albumRepository.findAll();
    }

    @Override
    public void addAlbum(AlbumDto albumDto) {
        albumRepository.save(albumMapper.toEntity(albumDto));
    }

    @Override
    public void updateAlbum(Long id, AlbumEntity album) {
        AlbumEntity existingAlbum = albumRepository.findById(id).orElse(null);

        existingAlbum.setName(album.getName());

        albumRepository.save(existingAlbum);

    }
}
