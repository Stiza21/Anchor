package com.example.anchor.repository;

import com.example.anchor.model.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByEmail(String email);
    Optional<User> findById(Integer id);
    boolean existsByEmail(String email);
    void update(User user);
    void delete(Integer id);
}