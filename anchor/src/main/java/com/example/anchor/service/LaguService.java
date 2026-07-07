package com.example.anchor.service;

import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.model.DTO.LaguForm;
import com.example.anchor.model.Lagu;
import com.example.anchor.repository.LaguRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LaguService {
    @Autowired
    private LaguRepository laguRepository;

    public List<Lagu> getAllLagu() {
        return laguRepository.getAllLagu();
    }

    public Lagu getLaguById(int idLagu) {
        return laguRepository.getLaguById(idLagu);
    }

    public List<Lagu> getLaguByName(String judulLagu) {
        return laguRepository.getLaguByName(judulLagu);
    }

    public List<Lagu> getLaguByIdAlbum(int idAlbum) {
        return laguRepository.getLaguByIdAlbum(idAlbum);
    }


    public List<LaguDTO> findSimilarSongs(String nama, double batasanSkore, int limitJumlah) {
        return laguRepository.findSimilarSongs(nama, batasanSkore, limitJumlah);
    }
    public void addLagu(LaguForm lagu) {
        try {
            laguRepository.addLagu(lagu);
        } catch (IOException e) {
            throw new RuntimeException("Failed to add Song " + e.getMessage(), e);
        }
    }

    public void deleteLagu(int idLagu) {
        laguRepository.deleteLagu(idLagu);
    }

    // filtering untuk DTO
    public List<LaguDTO> getLaguByNamaDTO(String nama) {
        return laguRepository.getLaguByNamaDTO(nama);
    }

    public LaguDTO getLaguByIdDTO(int idLagu) {
        return laguRepository.getLaguByIdDTO(idLagu);
    }

    public List<LaguDTO> getLaguByArtis(int idArtis) {
        return laguRepository.getLaguByArtisDTO(idArtis);
    }

    public List<LaguDTO> getLaguByAlbum(int idAlbum) {
        return laguRepository.getLaguByAlbumDTO(idAlbum);
    }

    public List<LaguDTO> getLaguByArtisAndAlbum(int idArtis, int idAlbum) {
        return laguRepository.getLaguByArtisAndAlbumDTO(idArtis, idAlbum);
    }

    public List<LaguDTO> getAllLaguDTO() {
        return laguRepository.getAllLaguDTO();
    }

    public List<LaguDTO> getTopLaguMingguIni(int banyak, LocalDate tanggal) {
        LocalDate awalMinggu = tanggal.minusDays(tanggal.getDayOfWeek().getValue() - 1);
        LocalDate akhirMinggu = awalMinggu.plusDays(6);

        return laguRepository.getTopLaguMingguIni(
                banyak,
                awalMinggu.atStartOfDay(),
                akhirMinggu.atTime(23, 59, 59)
        );
    }


    public List<LaguDTO> getLaguDTObyFilter(String search, Integer idartis, Integer idalbum) {
        List<LaguDTO> hasil = getAllLaguDTO();

        if (search != null) {
            hasil = hasil.stream()
                    .filter(lagu -> lagu.getJudulLagu().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (idartis != null) {
            hasil = hasil.stream()
                    .filter(lagu -> lagu.getIdArtis() == idartis)
                    .collect(Collectors.toList());
        }

        if (idalbum != null) {
            hasil = hasil.stream()
                    .filter(lagu -> lagu.getIdAlbum() == idalbum)
                    .collect(Collectors.toList());
        }

        return hasil;
    }

    public void deleteLaguFromAllKoleksi(int idLagu) {
        laguRepository.deleteLaguFromAllKoleksi(idLagu);
    }


    public int getKoleksiCountByLagu(int idLagu) {
        return laguRepository.getKoleksiCountByLagu(idLagu);
    }

    public List<LaguDTO> getLaguByKoleksi(int id) {
        return laguRepository.getLaguByKoleksiDTO(id);
    }
}