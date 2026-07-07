package com.example.anchor.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Base64;

@Data
@AllArgsConstructor
public class Artis {
    private int idartis;
    private String namaartis;
    private String bioartis;
    private byte[] gambarartis;
    private LocalDateTime tanggalbuat;

    public String getGambarBase64() {
        if (this.gambarartis == null || this.gambarartis.length == 0) {
            return null;
        }

        String base64String = Base64.getEncoder().encodeToString(this.gambarartis);
        return "data:image/jpeg;base64," + base64String;
    }
}