package com.example.anchor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Album {
    int idAlbum;
    String judulAlbum;
    int idArtis;
    String namaartis;
    LocalDate tanggalrilis;
    byte[] sampulAlbum;
    LocalDateTime tanggalBuat;

    public String getGambarBase64() {
        if (this.sampulAlbum == null || this.sampulAlbum.length == 0) {
            return null;
        }

        String base64String = Base64.getEncoder().encodeToString(this.sampulAlbum);
        return "data:image/jpeg;base64," + base64String;
    }
}