package com.example.anchor.model.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LaguForm {
    private String judulLagu;
    private Long idArtis;
    private Long idAlbum;

    @NotNull(message = "Duration is required")
    private Integer durasi;

    @NotNull(message = "Release date is required")
    @PastOrPresent(message = "Are you a Time Traveller ?")
    private LocalDate tanggalRilis;
    private MultipartFile gambarLagu;
}
