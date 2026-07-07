package com.example.anchor.service;

import com.example.anchor.model.User;
import com.example.anchor.repository.UserRepository;
import com.example.anchor.util.PasswordUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordUtil passwordUtil;
    private final KoleksiService koleksiService;

    public AuthService(UserRepository userRepository, PasswordUtil passwordUtil, KoleksiService koleksiService) {
        this.userRepository = userRepository;
        this.passwordUtil = passwordUtil;
        this.koleksiService = koleksiService;
    }
    
    public Map<String, Object> register(String email, String nama, String password, String peran, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        
        // udh ad emailnya blom
        if (userRepository.existsByEmail(email)) {
            response.put("success", false);
            response.put("message", "Email sudah terdaftar");
            return response;
        }
        
        // bikin user baru
        User user = new User();
        user.setEmail(email);
        user.setNama(nama);
        user.setPassword(passwordUtil.encodePassword(password));
        user.setPeran(peran != null ? peran : "member");
        user.setTanggalBuat(LocalDateTime.now());
        
        User savedUser = userRepository.save(user);
        //bikin koleksi default
        koleksiService.createDefaultFavoriteCollection(savedUser.getIdPengguna());

        // abis regis set seesionnya
        session.setAttribute("idPengguna", savedUser.getIdPengguna());
        session.setAttribute("email", savedUser.getEmail());
        session.setAttribute("nama", savedUser.getNama());
        session.setAttribute("peran", savedUser.getPeran());
        
        response.put("success", true);
        response.put("message", "Registrasi berhasil");
        response.put("user", Map.of(
            "idPengguna", savedUser.getIdPengguna(),
            "email", savedUser.getEmail(),
            "nama", savedUser.getNama(),
            "peran", savedUser.getPeran()
        ));
        
        return response;
    }
        
    public Map<String, Object> login(String email, String password, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        
        Optional<User> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "Email atau password salah");
            return response;
        }
        
        User user = userOpt.get();
        
        // cek pass
        if (!passwordUtil.matchesPassword(password, user.getPassword())) { 
            response.put("success", false);
            response.put("message", "Email atau password salah");
            return response;
        }
        
        session.setAttribute("idPengguna", user.getIdPengguna()); 
        session.setAttribute("email", user.getEmail());
        session.setAttribute("nama", user.getNama());
        session.setAttribute("peran", user.getPeran());
        
        response.put("success", true);
        response.put("message", "Login berhasil");
        response.put("user", Map.of(
            "idPengguna", user.getIdPengguna(),  
            "email", user.getEmail(),
            "nama", user.getNama(),
            "peran", user.getPeran()
        ));
        
        return response;
    }
    
    public Map<String, Object> logout(HttpSession session) {
        session.invalidate();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Logout berhasil");
        return response;
    }

    /* 
    public Map<String, Object> checkAuth(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        
        Integer idpengguna = (Integer) session.getAttribute("idpengguna");
        String email = (String) session.getAttribute("email");
        String nama = (String) session.getAttribute("nama");
        String peran = (String) session.getAttribute("peran");
        
        if (idpengguna != null) {
            response.put("authenticated", true);
            response.put("user", Map.of(
                "idPengguna", idpengguna,
                "email", email,
                "nama", nama,
                "peran", peran
            ));
        } else {
            response.put("authenticated", false);
            response.put("message", "Belum login");
        }
        
        return response;
    }

    */

}