package kz.midterm.spotifyCopy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class AlbumDto {
    private Long id;
    @JsonProperty("name")
    private String nameDto;
}
