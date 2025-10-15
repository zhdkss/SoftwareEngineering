package kz.midterm.spotifyCopy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SongDto {
    private Long id;
    @JsonProperty("title")
    private String titleDto;
    @JsonProperty("duration")
    private int durationDto;
    @JsonProperty("songDescription")
    private String songDescription;
    @JsonProperty("album")
    private AlbumDto albumDto;
    @JsonProperty("artist")
    private List<ArtistDto> artistDto;
}
