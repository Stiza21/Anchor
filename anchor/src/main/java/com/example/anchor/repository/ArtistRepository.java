package com.example.anchor.repository;

import com.example.anchor.model.Artis;
import com.example.anchor.model.DTO.ArtistForm;

import java.io.IOException;
import java.util.List;

public interface ArtistRepository {

    List<Artis> getArtisList();

    Artis getArtisById(int idartis);

    void addArtis(ArtistForm artis) throws IOException;
    void updateNama(int id, String nama);
    void updateBio(int id, String bio);
    void updateGambar(int id, byte[] gambar);
    void deleteArtis(int id);
}