package com.example.anchor.repository;

import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.model.DTO.LaguForm;
import com.example.anchor.model.Lagu;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LaguRepository {
    List<Lagu> getAllLagu();
    Lagu getLaguById(int idLagu);

    List<LaguDTO> getAllLaguDTO();

    List<LaguDTO> getTopLaguMingguIni(int banyak, LocalDateTime awal, LocalDateTime  akhir);

    List<LaguDTO> findSimilarSongs(String namaLagu, double batasanSkore, int limitJumlah);

    LaguDTO getLaguByIdDTO(int idLagu);

    List<Lagu> getLaguByName(String judulLagu);
    List<Lagu> getLaguByIdAlbum(int idAlbum);

    List<LaguDTO> getLaguByNamaDTO(String nama);
    List<LaguDTO> getLaguByArtisDTO(int idArtis);
    List<LaguDTO> getLaguByAlbumDTO(int idAlbum);
    List<LaguDTO> getLaguByArtisAndAlbumDTO(int idArtis, int idAlbum);

    void addLagu(LaguForm lagu) throws IOException;

    void deleteLaguFromAllKoleksi(int idLagu);

    int getKoleksiCountByLagu(int idLagu);

    void deleteLagu(int idLagu);

    List<LaguDTO> getLaguByKoleksiDTO(int id);
}