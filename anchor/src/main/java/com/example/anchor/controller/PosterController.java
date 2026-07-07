package com.example.anchor.controller;

import com.example.anchor.common.RequiredRole;
import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.service.LaguService;
import com.example.anchor.util.PdfGenerator;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.List;

@Controller
public class PosterController {

    private final LaguService laguService;
    private final PdfGenerator pdfGenerator;

    public PosterController(LaguService laguService, PdfGenerator pdfGenerator) {
        this.laguService = laguService;
        this.pdfGenerator = pdfGenerator;
    }

    @GetMapping("/poster")
    @RequiredRole({"admin"})
    public String root(Model model, HttpServletRequest request, HttpSession session) {
        
        model.addAttribute("peran", session.getAttribute("peran"));
        model.addAttribute("nama", session.getAttribute("nama"));
        model.addAttribute("page", "poster");

        List<LaguDTO> laguPeringkat = laguService.getTopLaguMingguIni(10, LocalDate.now());
        model.addAttribute("laguPeringkat", laguPeringkat);

        return "admin/Poster";
    }

    @GetMapping("/poster/download")
    @RequiredRole({"admin"})
    public ResponseEntity<byte[]> downloadPoster(HttpServletRequest request, HttpSession session) {
        try {
            List<LaguDTO> laguPeringkat = laguService.getTopLaguMingguIni(10, LocalDate.now());

            String htmlContent = generatePdfHtml(laguPeringkat);

            byte[] pdfBytes = pdfGenerator.generatePdfFromHtml(htmlContent);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "Top10SongsPoster_" +
                    LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".pdf");

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    private String generatePdfHtml(List<LaguDTO> songs) {
        StringBuilder htmlBuilder = new StringBuilder();
        htmlBuilder.append("<div class='song-list'>");

        for (int i = 0; i < songs.size(); i++) {
            LaguDTO song = songs.get(i);

            String imageBase64;
            if (song.getGambarLagu() != null && song.getGambarLagu().length > 0) {
                imageBase64 = song.getGambarBase64PNG();
            } else {
                imageBase64 = loadDefaultCover();
            }

            htmlBuilder.append("<div class='song-item'>")
                    .append("<div class='song-rank'>").append(i + 1).append("</div>")

                    .append("<div class='song-image'>")
                    .append("<img src='").append(imageBase64 == null ? "" : imageBase64).append("'/>")
                    .append("</div>")

                    .append("<div class='song-info'>")
                    .append("<div class='song-title'>").append(song.getJudulLagu()).append("</div>")
                    .append("<div class='song-artist'>").append(song.getNamaArtis()).append("</div>")
                    .append("<div class='song-album'>").append(song.getNamaAlbum()).append("</div>")
                    .append("</div>")

                    .append("<div class='song-saves'>").append(song.getJumlahKoleksi()).append(" saves</div>")

                    .append("</div>");
        }

        htmlBuilder.append("</div>");

        return pdfGenerator.createPdfHtml("Top 10 Songs This Week - " +
                        LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM d, yyyy")),
                htmlBuilder.toString());
    }

    private String loadDefaultCover() {
        try (InputStream is = getClass()
                .getResourceAsStream("/static/assets/icons/musicKuningK.png")) {

            if (is == null) {
                return "";
            }

            byte[] bytes = is.readAllBytes();
            return "data:image/png;base64," +
                    Base64.getEncoder().encodeToString(bytes);

        } catch (Exception e) {
            return "";
        }
    }


}