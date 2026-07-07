package com.example.anchor.controller;

import com.example.anchor.common.RequiredRole;
import com.example.anchor.model.Album;
import com.example.anchor.model.Artis;
import com.example.anchor.model.DTO.KoleksiLagu;
import com.example.anchor.model.Lagu;
import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.model.DTO.LaguForm;
import com.example.anchor.service.AlbumService;
import com.example.anchor.service.ArtistService;
import com.example.anchor.service.KoleksiService;
import com.example.anchor.service.LaguService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;


import java.util.List;
import java.util.stream.Collectors;


@Controller
@RequestMapping("/song")
public class LaguController {

    @Autowired
    LaguService laguService;
    @Autowired
    private AlbumService albumService;

    @Autowired
    private ArtistService artistService;

    @Autowired
    private KoleksiService koleksiService;

    @GetMapping({"", "/"})
    @RequiredRole({"member","admin"})
    public String halamanSongs(
            HttpSession session,
            Model model,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer artist,
            @RequestParam(required = false) Integer album
    ) {
        String peran = (String) session.getAttribute("peran");
        String nama = (String) session.getAttribute("nama");


        model.addAttribute("nama", nama);
        model.addAttribute("peran", peran);
        model.addAttribute("page", "song");

        // Kirim List
        List<Album> listAlbum = albumService.getAllAlbums();
        List<Artis> listArtis = artistService.getArtisList();

        //atribut
        model.addAttribute("listAlbum", listAlbum);
        model.addAttribute("listArtis", listArtis);

        // simpen filter
        model.addAttribute("currentSearch", search != null ? search : "");
        model.addAttribute("currentArtist", artist);
        model.addAttribute("currentAlbum", album);

        // untuk jumlah lagu per halaman
        int pageSize = 10;

        List<LaguDTO> allSongs = laguService.getLaguDTObyFilter(search, artist, album);//ambil lagu lagu nya 

        //bagian perhitungan untuk memmbagi total lagu dan mendapatkan jumlah halaman pagination
        int totalItems = allSongs.size();
        int totalPages = (int) Math.ceil((double) totalItems / pageSize);

        if (totalPages == 0) {
            totalPages = 1;
        }

        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, totalItems);

        List<LaguDTO> paginatedSongs;

        if (start >= totalItems) {
            paginatedSongs = new ArrayList<>();
        } else {
            paginatedSongs = allSongs.subList(start, end);
        }
        model.addAttribute("listLagu", paginatedSongs);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("currentPage", page);
        return "song/Song";
    }

    @PostMapping("/{id}/delete")
    @RequiredRole({"admin"})
    public String deleteSong(
            @PathVariable int id,
            HttpSession session,
            RedirectAttributes ra) {

        try {
            int banyakKolek = laguService.getKoleksiCountByLagu(id);
            laguService.deleteLagu(id);
            ra.addFlashAttribute("success", String.format("Song successfully deleted! Removed from %d collection(s).", banyakKolek));
            return "redirect:/song";
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed to delete song. Please try again.");
            return "redirect:/song/" + id;
        }
    }

    @PostMapping("/add")
    @RequiredRole({"admin"})
    public String addSong(
            @Valid @ModelAttribute("laguForm") LaguForm laguForm,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("laguForm", laguForm);
            model.addAttribute("listArtis", artistService.getArtisList());
            model.addAttribute("listAlbum", albumService.getAllAlbums());
            model.addAttribute("nama", session.getAttribute("nama"));
            model.addAttribute("peran", session.getAttribute("peran"));
            model.addAttribute("page", "song");

            return "song/AddSong";  // Kembali ke form page untuk menambah lagu
        }

        laguService.addLagu(laguForm);
        return "redirect:/song";
    }


    @GetMapping("/check")
    @ResponseBody
    public List<LaguDTO> checkSong(@RequestParam String name) {
        List<LaguDTO> listLagu = laguService.findSimilarSongs(name, 0.5, 10);
        return listLagu.isEmpty() ? List.of() : listLagu;
    }

    @GetMapping("/add")
    @RequiredRole({"admin"})
    public String addSongPage(HttpSession session, Model model) {

        model.addAttribute("laguForm", new LaguForm());
        model.addAttribute("listArtis", artistService.getArtisList());
        model.addAttribute("listAlbum", albumService.getAllAlbums());
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "song");

        return "song/AddSong";
    }

    @GetMapping("/{id}")
    @RequiredRole({"member", "admin"})
    public String laguDetail(@PathVariable int id, HttpSession session, Model model) {
        LaguDTO musik = laguService.getLaguByIdDTO(id);
        int idPengguna = (int) session.getAttribute("idPengguna");
        model.addAttribute("song", musik);
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "song");
        model.addAttribute("lagu", musik);
        List<KoleksiLagu> pilihanKoleksi = koleksiService.getKoleksiOptionsForLagu(idPengguna, id);
        model.addAttribute("pilihanKoleksi", pilihanKoleksi);

        return "Song/SongDetail";
    }

    @PostMapping("/add/collection/{idLagu}")
    @RequiredRole({"member"})
    public String addSongToCollection(@PathVariable int idLagu,
                                      @RequestParam int idKoleksi,
                                      HttpSession session,
                                      RedirectAttributes redirectAttributes) {

        try {
            koleksiService.addLaguToKoleksi(idKoleksi, idLagu);

            redirectAttributes.addFlashAttribute("success", "Song successfully added to collection!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add song. It may already exist in the collection.");
        }

        return "redirect:/song/" + idLagu;
    }
}