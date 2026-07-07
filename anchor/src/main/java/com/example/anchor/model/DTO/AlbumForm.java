package com.example.anchor.model.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlbumForm {

    @NotBlank(message = "Album name is required")
    @Size(min = 1, max = 255, message = "Album name must be between 1 and 255 characters")
    private String judulAlbum;

    @NotNull(message = "Artist is required")
    private Integer idArtis;

    @NotNull(message = "Release date is required")
    @PastOrPresent(message = "Are you a Time Traveller ?")
    private LocalDate tanggalRilis;

    private MultipartFile sampulAlbum;

    public boolean hasImage() {
        return sampulAlbum != null && !sampulAlbum.isEmpty();
    }
}