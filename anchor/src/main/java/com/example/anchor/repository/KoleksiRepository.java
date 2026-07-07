package com.example.anchor.repository;

import com.example.anchor.model.DTO.KoleksiForm;
import com.example.anchor.model.DTO.KoleksiLagu;
import com.example.anchor.model.Koleksi;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface KoleksiRepository {


    List<Koleksi> getKoleksiByIdPengguna(int idPengguna);

    void addKoleksi(KoleksiForm koleksi);

    void addFavKoleksi(int idKoleksi);

    void deleteKoleksi(int idKoleksi);

    void addLaguToKoleksi(int idKoleksi, int idLagu);

    void removeLaguFromKoleksi(int idKoleksi, int idLagu);

    Koleksi getKoleksiByIdKoleksi(int id);

    List<KoleksiLagu> getKoleksiLaguByPenggunaAndLagu(int idPengguna, int idLagu);
    
}