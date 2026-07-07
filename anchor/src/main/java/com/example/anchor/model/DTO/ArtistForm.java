package com.example.anchor.model.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ArtistForm {

    @NotBlank(message = "Artist name is required")
    @Size(min = 1, max = 255, message = "Artist name must be between 1 and 255 characters")
    private String namaartis;

    @Size(max = 5000, message = "Biography is too long")
    private String bioartis;

    private MultipartFile gambarartis;

    public boolean hasImage() {
        return gambarartis != null && !gambarartis.isEmpty();
    }
}