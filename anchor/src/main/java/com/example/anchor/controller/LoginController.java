package com.example.anchor.controller;

import com.example.anchor.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class LoginController {
    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String loginView(HttpSession session) {
        if (session.getAttribute("idpengguna") != null) {
            return "redirect:/";
        }
        return "login";
    }


    @PostMapping("/login")
    public String loginUser(@RequestParam("email") String email,
                            @RequestParam("password") String password,
                            Model model,
                            HttpSession session) {
        
        Map<String, Object> result = authService.login(email, password, session);

        if ((Boolean) result.get("success")) {
            return "redirect:/";
        } else {
            model.addAttribute("status", "failed");
            model.addAttribute("message", result.get("message"));
            return "login";
        }
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        authService.logout(session);
        return "redirect:/";
    }
}