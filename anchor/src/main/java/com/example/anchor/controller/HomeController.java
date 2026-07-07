package com.example.anchor.controller;

import com.example.anchor.common.RequiredRole;
import com.example.anchor.model.Album;
import com.example.anchor.model.Artis;
import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.service.AlbumService;
import com.example.anchor.service.ArtistService;
import com.example.anchor.service.LaguService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
public class HomeController {

    private final LaguService laguService;
    private final ArtistService artistService;
    private final AlbumService albumService;

    public HomeController(LaguService laguService, ArtistService artistService, AlbumService albumService) {
        this.laguService = laguService;
        this.artistService = artistService;
        this.albumService = albumService;
    }

    @GetMapping({"", "/","/home"})
    @RequiredRole({"*"})
    public String root(Model model, HttpServletRequest request, HttpSession session) {
        String peran = "guest";
        String nama = "guest";
        if (session != null && session.getAttribute("peran") != null) {
            nama = (String) session.getAttribute("nama");
            peran = (String) session.getAttribute("peran");
        }
        model.addAttribute("peran", peran);
        model.addAttribute("nama", nama);
        model.addAttribute("page", "home");
        prepareModelAttributes(model);

        return "DasborHome";
    }

    private void prepareModelAttributes(Model model) {
        // ambil 3 lagu terbaik minggu ini
        List<LaguDTO> laguSlide = laguService.getTopLaguMingguIni(3, LocalDate.now());
        model.addAttribute("laguSlide", laguSlide);

        // ambil 10 lagu terbaik minggu ini
        List<LaguDTO> laguPeringkat = laguService.getTopLaguMingguIni(10, LocalDate.now());
        model.addAttribute("laguPeringkat", laguPeringkat);

        // untuk mengambil artis 
        List<Artis> allArtists = artistService.getArtisList();
        allArtists = allArtists.subList(0, Math.min(allArtists.size(), 5));
        model.addAttribute("artists", allArtists);

        // untuk mengambil album
        List<Album> allAlbums = albumService.getAllAlbums();
        allAlbums = allAlbums.subList(0, Math.min(allAlbums.size(), 7));
        model.addAttribute("albums", allAlbums);


        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
            String laguPeringkatJson = mapper.writeValueAsString(laguPeringkat);
            model.addAttribute("laguPeringkatJson", laguPeringkatJson);
        } catch (Exception e) {
            model.addAttribute("laguPeringkatJson", "[]");
        }
    }

}