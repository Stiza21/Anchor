package com.example.anchor.model.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KoleksiLagu {
    private int idKoleksi;
    private String namaKoleksi;
    private boolean bisaTambah;
}
