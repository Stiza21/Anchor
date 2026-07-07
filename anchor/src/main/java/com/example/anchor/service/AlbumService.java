package com.example.anchor.service;

import com.example.anchor.model.Album;
import com.example.anchor.model.DTO.AlbumForm;
import com.example.anchor.model.Lagu;
import com.example.anchor.repository.AlbumRepository;
import com.example.anchor.repository.LaguRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    @Autowired
    private LaguRepository laguRepository;

    public List<Album> getAllAlbums() {
        return albumRepository.getAlbumList();
    }

    public Album getAlbumById(int id) {
        return albumRepository.getAlbumById(id);
    }

    public List<Album> getAlbumsByArtisId(int idArtis) {
        return albumRepository.getAlbumsByArtisId(idArtis);
    }

    public void createAlbum(AlbumForm album) {


        try {
            albumRepository.addAlbum(album);
        } catch (IOException e) {
            throw new RuntimeException("Failed to add album " + e.getMessage(), e);
        }
    }

    public void updateJudul(int id, String judul){
        albumRepository.updateJudul(id, judul);
    }
    public void updateSampul(int id, byte[] sampul){
        albumRepository.updateSampul(id, sampul);
    }

    public void deleteAlbum(int id) {
        List<Lagu> listLagu = laguRepository.getLaguByIdAlbum(id);

        //looping untuk delete lagu
        for(Lagu lagu : listLagu){
            laguRepository.deleteLagu(lagu.getIdLagu());
        }

        albumRepository.deleteAlbum(id);
    }
}