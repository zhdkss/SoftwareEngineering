package kz.midterm.spotifyCopy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArtistDto {
    private Long id;
    @JsonProperty("name")
    private String nameDto;
    @JsonProperty("country")
    private String countryDto;
}

