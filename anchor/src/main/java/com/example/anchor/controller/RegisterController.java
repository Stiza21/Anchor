package com.example.anchor.controller;

import com.example.anchor.model.User;
import com.example.anchor.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    private final AuthService authService;
    
    public RegisterController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/register")
    public String registerView(HttpSession session, Model model) {
        if (session.getAttribute("idpengguna") != null) {
            return "redirect:/";
        }
        
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") User user, 
                               BindingResult bindingResult, 
                               HttpSession session) {
        
        if (user.getPassword() != null && user.getConfirmPassword() != null && 
            !user.getPassword().equals(user.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "PasswordMismatch", "Passwords do not match");
        }
        
        if (bindingResult.hasErrors()) {
            return "register";
        }
        
        var result = authService.register(
            user.getEmail(),
            user.getNama(),
            user.getPassword(),
            user.getPeran(),
            session
        );
        
        if (!(Boolean) result.get("success")) {
            bindingResult.rejectValue("email", "EmailError", result.get("message").toString());
            return "register";
        }
        
        return "redirect:/";
    }
}