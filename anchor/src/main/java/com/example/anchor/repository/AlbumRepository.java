package com.example.anchor.repository;

import com.example.anchor.model.Album;
import com.example.anchor.model.DTO.AlbumForm;

import java.io.IOException;
import java.util.List;

public interface AlbumRepository {
    List<Album> getAlbumList();
    Album getAlbumById(int id);
    List<Album> getAlbumsByArtisId(int idArtis);
    void addAlbum(AlbumForm album) throws IOException;
    void updateJudul(int id, String judul);
    void updateSampul(int id, byte[] sampul);
    void deleteAlbum(int id);
}