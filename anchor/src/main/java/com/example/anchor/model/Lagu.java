package com.example.anchor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Lagu {
    private int idLagu;
    private String judulLagu;
    private int idAlbum;
    private int durasi;
    private LocalDate tanggalrilis;
    private byte[] gambarLagu;
    private LocalDateTime tanggalBuat;

    public String getGambarBase64() {
        if (this.gambarLagu == null || this.gambarLagu.length == 0) {
            return null;
        }

        String base64String = Base64.getEncoder().encodeToString(this.gambarLagu);
        return "data:image/jpeg;base64," + base64String;
    }
}
