package com.example.anchor.service;

import com.example.anchor.model.Album;
import com.example.anchor.model.Artis;
import com.example.anchor.model.DTO.ArtistForm;
import com.example.anchor.model.Lagu;
import com.example.anchor.repository.AlbumRepository;
import com.example.anchor.repository.ArtistRepository;
import com.example.anchor.repository.LaguRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class ArtistService {
    @Autowired
    private ArtistRepository artistRepository;
    @Autowired
    private AlbumRepository albumRepository;
    @Autowired
    private LaguRepository laguRepository;

    public List<Artis> getArtisList() {
        return artistRepository.getArtisList();
    }

    public Artis getArtisById(int id) {
        return artistRepository.getArtisById(id);
    }

    ;

    public void addArtis(ArtistForm artis) {
        try {
            artistRepository.addArtis(artis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to add Artitst " + e.getMessage(), e);
        }
    }

    ;

    public void updateNama(int id, String nama) {
        artistRepository.updateNama(id, nama);
    }

    ;

    public void updateBio(int id, String bio) {
        artistRepository.updateBio(id, bio);
    }

    ;

    public void updateGambar(int id, byte[] gambar) {
        artistRepository.updateGambar(id, gambar);
    }

    ;

    public void deleteArtis(int id) {
        List<Album> albumList = albumRepository.getAlbumsByArtisId(id);
        for (Album album : albumList) {
            List<Lagu> listLagu = laguRepository.getLaguByIdAlbum(id);
            //looping untuk delete lagu
            for (Lagu lagu : listLagu) {
                laguRepository.deleteLagu(lagu.getIdLagu());

            }
            albumRepository.deleteAlbum(id);
        }


        artistRepository.deleteArtis(id);
    }

    ;
}
