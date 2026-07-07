package com.example.anchor.model.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KoleksiForm {

    @NotBlank(message = "Collection name is required")
    @Size(min = 1, max = 255, message = "Collection name must be between 1 and 255 characters")
    private String namaKoleksi;

    private Integer idPengguna;
    private boolean isFavorit = false;
}