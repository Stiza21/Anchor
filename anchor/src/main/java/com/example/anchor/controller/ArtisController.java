package com.example.anchor.controller;

import com.example.anchor.common.RequiredRole;
import com.example.anchor.model.Album;
import com.example.anchor.model.Artis;
import com.example.anchor.model.DTO.ArtistForm;
import com.example.anchor.service.AlbumService;
import com.example.anchor.service.ArtistService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/artist")
public class ArtisController {

    @Autowired
    private ArtistService artistService;

    @Autowired
    private AlbumService albumService;

    @GetMapping({"", "/"})
    @RequiredRole({"member", "admin"})
    public String artis(HttpSession session, Model model) {
        List<Artis> artisList = artistService.getArtisList();

        model.addAttribute("artisList", artisList);
        model.addAttribute("artistForm", new ArtistForm());
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "artist");
        return "artis/ArtisList";
    }

    @GetMapping("/{id}")
    @RequiredRole({"member", "admin"})
    public String artisDetail(@PathVariable("id") int id, HttpSession session, Model model) {
        Artis artis = artistService.getArtisById(id);

        List<Album> albums = albumService.getAlbumsByArtisId(id);

        model.addAttribute("artis", artis);
        model.addAttribute("albums", albums);
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "artist");
        return "artis/ArtisDetail";
    }

    @GetMapping("/add")
    @RequiredRole({"admin"})
    public String addArtistPage(HttpSession session, Model model) {

        model.addAttribute("artistForm", new ArtistForm());
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "artist");

        return "artis/AddArtist";
    }

    @PostMapping("/add")
    @RequiredRole({"admin"})
    public String addArtist(
            @Valid @ModelAttribute("artistForm") ArtistForm artistForm,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("artistForm", artistForm);
            model.addAttribute("nama", session.getAttribute("nama"));
            model.addAttribute("peran", session.getAttribute("peran"));
            model.addAttribute("page", "artist");

            return "artis/AddArtist";  // Kembali ke form page buat tambah artis by admin
        }

        artistService.addArtis(artistForm);
        return "redirect:/artist";
    }


    @PostMapping("/{id}/delete")
    @RequiredRole({"admin"})
    public String deleteArtist(
            @PathVariable int id,
            HttpSession session,
            RedirectAttributes ra) {

        try {
            int albumBanyak = albumService.getAlbumsByArtisId(id).size();
            artistService.deleteArtis(id);
            ra.addFlashAttribute("success", String.format("Song successfully deleted! Also deleted %d Album Associated with it!", albumBanyak));
            return "redirect:/artist";
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed to delete artist. It may have associated albums or songs.");
            return "redirect:/artist/" + id;
        }
    }
}