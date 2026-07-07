package com.example.anchor.repository.jdbc;

import com.example.anchor.model.User;
import com.example.anchor.repository.UserRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserJdbc implements UserRepository {

    private final JdbcTemplate jdbcTemplate;
    
    private final RowMapper<User> userRowMapper = (rs, rowNum) -> {
        User user = new User();
        user.setIdPengguna(rs.getInt("idPengguna"));
        user.setEmail(rs.getString("email"));
        user.setNama(rs.getString("nama"));
        user.setPassword(rs.getString("password"));  
        user.setPeran(rs.getString("peran"));
        user.setTanggalBuat(rs.getTimestamp("tanggalBuat").toLocalDateTime()); 
        return user;
    };

    public UserJdbc(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public User save(User user) {
        if (user.getIdPengguna() == null) {
            return insert(user);
        } else {
            update(user);
            return user;
        }
    }

    private User insert(User user) {
        String sql = "INSERT INTO pengguna (email, nama, password, peran) VALUES (?, ?, ?, ?) RETURNING idPengguna";
        
        try {
            Integer generatedId = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                user.getEmail(),
                user.getNama(),
                user.getPassword(),
                user.getPeran() != null ? user.getPeran() : "member"
            );
            
            if (generatedId != null) {
                user.setIdPengguna(generatedId);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to insert user", e);
        }
        
        return user;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        String sql = "SELECT * FROM pengguna WHERE email = ?";
        try {
            User user = jdbcTemplate.queryForObject(sql, userRowMapper, email);
            return Optional.ofNullable(user);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<User> findById(Integer id) {
        String sql = "SELECT * FROM pengguna WHERE idPengguna = ?";  
        try {
            User user = jdbcTemplate.queryForObject(sql, userRowMapper, id);
            return Optional.ofNullable(user);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean existsByEmail(String email) {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE email = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, email);
        return count != null && count > 0;
    }

    @Override
    public void update(User user) {
        String sql = "UPDATE pengguna SET email = ?, nama = ?, password = ?, peran = ? WHERE idPengguna = ?";  
        jdbcTemplate.update(sql, 
            user.getEmail(), 
            user.getNama(), 
            user.getPassword(), 
            user.getPeran(), 
            user.getIdPengguna());
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM pengguna WHERE idPengguna = ?"; 
        jdbcTemplate.update(sql, id);
    }
}