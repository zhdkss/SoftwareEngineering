package kz.midterm.spotifyCopy.controller;

import kz.midterm.spotifyCopy.dto.ArtistDto;
import kz.midterm.spotifyCopy.service.ArtistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/artist")

public class ArtistController {
    private final ArtistService artistService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(artistService.getAll(), HttpStatus.OK);

    }
    @PostMapping
    public ResponseEntity<?> addCountry(@RequestBody ArtistDto artistDto){
        artistService.addArtist(artistDto);
        return new ResponseEntity<>(HttpStatus.OK);

    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable(name = "id") Long id, @RequestBody ArtistDto artistDto){
        artistService.updateArtist(id,artistDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
