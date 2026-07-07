/*

package com.example.anchor.service;

import com.example.anchor.model.User;
import com.example.anchor.repository.UserRepository;
import com.example.anchor.util.PasswordUtil;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final PasswordUtil passwordUtil;
    
    public UserService(UserRepository userRepository, PasswordUtil passwordUtil) {
        this.userRepository = userRepository;
        this.passwordUtil = passwordUtil;
    }
    
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
    
    public User updateUser(Integer id, String email, String nama, String peran) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            return null;
        }
        
        User user = userOpt.get();
        user.setEmail(email);
        user.setNama(nama);
        user.setPeran(peran);
        
        userRepository.update(user);
        return user;
    }
    
    public boolean changePassword(Integer id, String currentPassword, String newPassword) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            return false;
        }
        
        User user = userOpt.get();
        
        // Verify current password
        if (!passwordUtil.matchesPassword(currentPassword, user.getPassword())) {  
            return false;
        }
        
        // Update password
        user.setPassword(passwordUtil.encodePassword(newPassword)); 
        userRepository.update(user);
        return true;
    }
    
    public boolean deleteUser(Integer id) {
        try {
            userRepository.delete(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

 */