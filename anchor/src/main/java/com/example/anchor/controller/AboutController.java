package com.example.anchor.controller;

import com.example.anchor.common.RequiredRole;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/about")
public class AboutController {

    @GetMapping({"", "/"})
    @RequiredRole("*")
    public String about(HttpSession session, Model model) {
        String peran = "guest";
        String nama = "guest";
        if (session != null && session.getAttribute("peran") != null) {
            nama = (String) session.getAttribute("nama");
            peran = (String) session.getAttribute("peran");
        }
        model.addAttribute("peran", peran);
        model.addAttribute("nama", nama);
        model.addAttribute("page", "about");

        return "About";
    }
}
