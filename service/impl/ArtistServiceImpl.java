package kz.midterm.spotifyCopy.service.impl;

import kz.midterm.spotifyCopy.Entity.ArtistEntity;
import kz.midterm.spotifyCopy.dto.ArtistDto;
import kz.midterm.spotifyCopy.mapper.ArtistMapper;
import kz.midterm.spotifyCopy.repository.ArtistRepository;
import kz.midterm.spotifyCopy.service.ArtistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ArtistServiceImpl implements ArtistService {
    private final ArtistRepository artistRepository;
    private final ArtistMapper artistMapper;
    @Override
    public List<ArtistEntity> getAll() {
        return artistRepository.findAll();
    }

    @Override
    public void addArtist(ArtistDto artistDto) {
        artistRepository.save(artistMapper.toEntity(artistDto));
    }

    @Override
    public ArtistDto updateArtist(Long id, ArtistDto artistDto) {
        ArtistEntity existingArtist = artistRepository.findById(id)
                .orElse(null);

        existingArtist.setName(artistDto.getNameDto());
        existingArtist.setCountry(artistDto.getCountryDto());

        ArtistEntity saved = artistRepository.save(existingArtist);
        return artistMapper.toDto(saved);
    }

}
