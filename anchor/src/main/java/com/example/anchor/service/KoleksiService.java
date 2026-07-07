package com.example.anchor.service;

import com.example.anchor.model.DTO.KoleksiForm;
import com.example.anchor.model.DTO.KoleksiLagu;
import com.example.anchor.model.Koleksi;
import com.example.anchor.repository.KoleksiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class KoleksiService {
    @Autowired
    private KoleksiRepository koleksiRepository;

    public List<Koleksi> getKoleksiByIdPengguna(int idPengguna) {
        return koleksiRepository.getKoleksiByIdPengguna(idPengguna);
    }

    public void createDefaultFavoriteCollection(int idPengguna) {
        KoleksiForm favoriteCollection = new KoleksiForm();
        favoriteCollection.setIdPengguna(idPengguna);
        favoriteCollection.setNamaKoleksi("Favorite Songs"); // atau "Lagu Favorit"
        favoriteCollection.setFavorit(true);
        
        koleksiRepository.addKoleksi(favoriteCollection);
    }

    public void addKoleksi(KoleksiForm koleksi) {
        koleksiRepository.addKoleksi(koleksi);
    }


    public void deleteKoleksi(int idKoleksi) {
        koleksiRepository.deleteKoleksi(idKoleksi);
    }

    public void addLaguToKoleksi(int idKoleksi, int idLagu) {
        koleksiRepository.addLaguToKoleksi(idKoleksi, idLagu);
    }

    public void removeLaguFromKoleksi(int idKoleksi, int idLagu) {
        koleksiRepository.removeLaguFromKoleksi(idKoleksi, idLagu);
    }

    public Koleksi getKoleksiByIdKoleksi(int id) {
        return koleksiRepository.getKoleksiByIdKoleksi(id);
    }

    public  List<KoleksiLagu>getKoleksiOptionsForLagu (int idPengguna, int idLagu) {
        return  koleksiRepository.getKoleksiLaguByPenggunaAndLagu(idPengguna, idLagu);
    }
}
