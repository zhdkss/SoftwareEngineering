package kz.midterm.spotifyCopy.controller;

import kz.midterm.spotifyCopy.Entity.AlbumEntity;
import kz.midterm.spotifyCopy.dto.AlbumDto;
import kz.midterm.spotifyCopy.mapper.AlbumMapper;
import kz.midterm.spotifyCopy.service.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/album")
public class AlbumController {
    private final AlbumService albumService;
    private final AlbumMapper albumMapper;

    @GetMapping
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(albumService.getAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody AlbumDto albumDto){
        albumService.addAlbum(albumDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable(name="id")Long id,
                                    @RequestBody AlbumDto albumDto){
        albumService.updateAlbum(id, albumMapper.toEntity(albumDto));
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
