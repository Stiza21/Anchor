package com.example.anchor.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer idPengguna;
    
    @NotNull
    @Size(min = 2, max = 255)
    private String email;
    
    @NotNull
    @Size(min = 2, max = 255)
    private String nama;
    
    @NotNull
    @Size(min = 6, max = 255)
    private String password;
    

    private String peran;
    private LocalDateTime tanggalBuat;
    
    @NotNull
    @Size(min = 6, max = 255)
    private String confirmPassword;
}