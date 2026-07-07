package com.example.anchor.model.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LaguDTO {
    private int idLagu;
    private String judulLagu;
    private int idAlbum;
    private int durasi; // in seconds
    private LocalDate tanggalRilis;
    private byte[] gambarLagu;
    private LocalDateTime tanggalBuat;
    private String namaArtis;
    private String namaAlbum;
    private int idArtis;
    private int jumlahKoleksi;

    public LaguDTO(int idLagu, String judulLagu, int idAlbum, int durasi,
                   LocalDate tanggalRilis, byte[] gambarLagu, LocalDateTime tanggalBuat,
                   String namaArtis, String namaAlbum, int idArtis) {
        this.idLagu = idLagu;
        this.judulLagu = judulLagu;
        this.idAlbum = idAlbum;
        this.durasi = durasi;
        this.tanggalRilis = tanggalRilis;
        this.gambarLagu = gambarLagu;
        this.tanggalBuat = tanggalBuat;
        this.namaArtis = namaArtis;
        this.namaAlbum = namaAlbum;
        this.idArtis = idArtis;
        this.jumlahKoleksi = 0; 
    }
    public String getGambarBase64() {
        if (this.gambarLagu == null || this.gambarLagu.length == 0) {
            return null;
        }

        String base64String = Base64.getEncoder().encodeToString(this.gambarLagu);
        return "data:image/jpeg;base64," + base64String;
    }

    public String getGambarBase64PNG() {
        if (this.gambarLagu == null || this.gambarLagu.length == 0) {
            return null;
        }

        String base64String = Base64.getEncoder().encodeToString(this.gambarLagu);
        return "data:image/png;base64," + base64String;
    }

    public String getDurasiFormat() {
        int minutes = this.durasi / 60;
        int seconds = this.durasi % 60;
        return String.format("%d:%02d", minutes, seconds);
    }
}