package com.example.anchor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Base64;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Koleksi {
    private int idKoleksi; 
    private int idPengguna; 
    private String namaKoleksi; 
    private boolean isFavorit;
    private byte[] gambarLagu;
    private int jumlahLagu;
    private LocalDateTime tanggalBuat;

    public Koleksi(int idPengguna, String namaKoleksi, boolean isFavorit) {
        this.idPengguna = idPengguna;
        this.namaKoleksi = namaKoleksi;
        this.isFavorit = isFavorit;
    }

    public String getGambarBase64() {
        if (this.gambarLagu == null || this.gambarLagu.length == 0) {
            return null;
        }

        String base64String = Base64.getEncoder().encodeToString(this.gambarLagu);
        return "data:image/jpeg;base64," + base64String;
    }

}
