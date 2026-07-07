package com.example.anchor.controller;

import com.example.anchor.common.RequiredRole;
import com.example.anchor.model.Album;
import com.example.anchor.model.DTO.KoleksiForm;
import com.example.anchor.model.DTO.KoleksiLagu;
import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.model.Koleksi;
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

import java.util.stream.Collectors;

import java.util.List;

@Controller
@RequestMapping("/collection")
public class KoleksiController {

    @Autowired
    private  KoleksiService koleksiService;
    @Autowired
    private LaguService laguService;

    @GetMapping({"","/"})
    @RequiredRole({"member"})
    public String Koleksi(HttpSession session, Model model){

        int idPengguna = (int)session.getAttribute("idPengguna");
        List<Koleksi> koleksi = koleksiService.getKoleksiByIdPengguna(idPengguna);

        model.addAttribute("listKoleksi", koleksi);
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "collection");
        model.addAttribute("koleksiForm", new KoleksiForm());

        return "collection/Collection";
    }

    @GetMapping("/add")
    @RequiredRole({"member"})
    public String addCollectionPage(HttpSession session, Model model) {

        model.addAttribute("koleksiForm", new KoleksiForm());
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "collection");

        return "collection/AddCollection";
    }

    @GetMapping("/{id}")
    @RequiredRole({"member"})
    public String collectionDetail(
            @PathVariable int id,
            HttpSession session,
            Model model
    ) {
        int idPengguna = (int) session.getAttribute("idPengguna");
        String nama = (String) session.getAttribute("nama");

        Koleksi koleksi = koleksiService.getKoleksiByIdKoleksi(id);

        List<LaguDTO> listLagu = laguService.getLaguByKoleksi(id);

        model.addAttribute("koleksi", koleksi);
        model.addAttribute("listLagu", listLagu);
        model.addAttribute("pengguna", nama);
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "collection");

        return "collection/CollectionDetail";
    }
    @PostMapping("/add")
    @RequiredRole({"member"})
    public String addCollection(
            @Valid @ModelAttribute("koleksiForm") KoleksiForm koleksiForm,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        int idPengguna = (int) session.getAttribute("idPengguna");

        if (bindingResult.hasErrors()) {
            model.addAttribute("koleksiForm", koleksiForm);
            model.addAttribute("nama", session.getAttribute("nama"));
            model.addAttribute("peran", session.getAttribute("peran"));
            model.addAttribute("page", "collection");

            return "collection/AddCollection";  // Kembali ke form page bagian menambah koleksi 
        }

        koleksiForm.setIdPengguna(idPengguna);
        koleksiService.addKoleksi(koleksiForm);

        return "redirect:/collection";
    }

    @GetMapping("/check")
    @ResponseBody
    @RequiredRole({"member"})
    public List<Koleksi> checkCollection(
            @RequestParam String name,
            HttpSession session) {

        int idPengguna = (int) session.getAttribute("idPengguna");
        List<Koleksi> userCollections = koleksiService.getKoleksiByIdPengguna(idPengguna);

        List<Koleksi> similarCollections = userCollections.stream()
                .filter(koleksi -> koleksi.getNamaKoleksi().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());

        return similarCollections.isEmpty() ? List.of() : similarCollections;
    }


    @PostMapping("/{idKoleksi}/remove-song")
    @RequiredRole({"member"})
    public String removeSongFromCollection(
            @PathVariable int idKoleksi,
            @RequestParam int idLagu,
            HttpSession session,
            RedirectAttributes ra) {
       
        try {
            koleksiService.removeLaguFromKoleksi(idKoleksi, idLagu);
            ra.addFlashAttribute("success", "Song successfully removed from collection!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed to remove song. Please try again.");
        }

        return "redirect:/collection/" + idKoleksi;
    }

    @GetMapping("/{idKoleksi}/song/{idLagu}")
    @RequiredRole({"member"})
    public String songDetailFromCollection(
            @PathVariable int idKoleksi,
            @PathVariable int idLagu,
            HttpSession session,
            Model model) {

        int idPengguna = (int) session.getAttribute("idPengguna");

   
        LaguDTO musik = laguService.getLaguByIdDTO(idLagu);

        List<KoleksiLagu> pilihanKoleksi = koleksiService.getKoleksiOptionsForLagu(idPengguna, idLagu);

        model.addAttribute("song", musik);
        model.addAttribute("lagu", musik);
        model.addAttribute("pilihanKoleksi", pilihanKoleksi);
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("page", "collection");


        model.addAttribute("fromCollection", true);
        model.addAttribute("idKoleksi", idKoleksi);

        return "song/SongDetailCollection";
    }


    @PostMapping("/{id}/delete")
    @RequiredRole({"member"})
    public String deleteCollection(
            @PathVariable int id,
            HttpSession session,
            RedirectAttributes ra) {

        Integer idPengguna = (Integer) session.getAttribute("idPengguna");

        try {
            Koleksi koleksi = koleksiService.getKoleksiByIdKoleksi(id);
            if (koleksi.getIdPengguna() != idPengguna) {
                ra.addFlashAttribute("error", "You don't have permission to delete this collection.");
                return "redirect:/collection";
            }

            int songCount = laguService.getLaguByKoleksi(id).size();

            koleksiService.deleteKoleksi(id);

            ra.addFlashAttribute("success",
                    String.format("Collection successfully deleted! Removed %d song(s).", songCount));
            return "redirect:/collection";

        } catch (Exception e) {
            ra.addFlashAttribute("error", "Failed to delete collection. Please try again.");
            return "redirect:/collection/" + id;
        }
    }

}
