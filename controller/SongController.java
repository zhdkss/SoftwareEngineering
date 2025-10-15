package kz.midterm.spotifyCopy.controller;

import kz.midterm.spotifyCopy.dto.SongDto;
import kz.midterm.spotifyCopy.service.SongService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/song")
public class SongController {
    private final SongService songService;
    @GetMapping
    public ResponseEntity<?>getAll(){
        return new ResponseEntity<>(songService.getAll(), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id){
        return new ResponseEntity<>(songService.getById(id), HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody SongDto songDto){
        return new ResponseEntity<>(songService.addSong(songDto), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(@PathVariable("id") Long id, @RequestBody SongDto songDto){
        return new ResponseEntity<>(songService.updateSong(id,songDto), HttpStatus.OK);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable("id") Long id){
        if(songService.deleteItem(id)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
