package com.example.anchor.controller;

import com.example.anchor.common.RequiredRole;
import com.example.anchor.model.Album;
import com.example.anchor.model.Artis;
import com.example.anchor.model.DTO.AlbumForm;
import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.model.Lagu;
import com.example.anchor.service.AlbumService;
import com.example.anchor.service.ArtistService;
import com.example.anchor.service.LaguService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/album")
public class AlbumController {

    @Autowired
    private AlbumService albumService;
    @Autowired
    private LaguService laguService;
    @Autowired
    private ArtistService artistService;

    @GetMapping({"", "/"})
    @RequiredRole({"member", "admin"})
    public String albumList(HttpSession session, Model model) {
        List<Album> albums = albumService.getAllAlbums();
        List<Artis> listArtis = artistService.getArtisList();

        model.addAttribute("listAlbum", albums);
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("listArtis", listArtis);
        model.addAttribute("albumForm", new AlbumForm());
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "album");

        return "album/AlbumList";
    }

    @GetMapping("/{id}")
    @RequiredRole({"member", "admin"})
    public String albumDetail(@PathVariable int id, HttpSession session, Model model) {
        Album album = albumService.getAlbumById(id);
        List<LaguDTO> listLagu = laguService.getLaguByAlbum(id);
        model.addAttribute("album", album);
        model.addAttribute("listLagu", listLagu);
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "album");

        return "album/AlbumDetail";
    }

    @GetMapping("/add")
    @RequiredRole({"admin"})
    public String addAlbumPage(HttpSession session, Model model) {


        model.addAttribute("albumForm", new AlbumForm());
        model.addAttribute("listArtis", artistService.getArtisList());
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "album");

        return "album/AddAlbum";
    }

    @PostMapping("/add")
    @RequiredRole({"admin"})
    public String addAlbum(
            @Valid @ModelAttribute("albumForm") AlbumForm albumForm,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {


        if (bindingResult.hasErrors()) {
            model.addAttribute("albumForm", albumForm);
            model.addAttribute("listArtis", artistService.getArtisList());
            model.addAttribute("nama", session.getAttribute("nama"));
            model.addAttribute("peran", session.getAttribute("peran"));
            model.addAttribute("page", "album");

            return "album/AddAlbum";  // Kembali ke form page buat add album 
        }

        albumService.createAlbum(albumForm);
        return "redirect:/album";
    }

    @PostMapping("/{id}/delete")
    @RequiredRole({"admin"})
    public String deleteAlbum(
            @PathVariable int id,
            HttpSession session,
            RedirectAttributes ra) {

        try {
            int laguBanyak = laguService.getLaguByKoleksi(id).size();
            albumService.deleteAlbum(id);
            ra.addFlashAttribute("success", String.format("Album and %d Song successfully deleted!", laguBanyak));
            return "redirect:/album";
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed to delete album. It may have associated songs.");
            return "redirect:/album/" + id;
        }
    }


}