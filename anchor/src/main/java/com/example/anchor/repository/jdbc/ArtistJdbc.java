package com.example.anchor.repository.jdbc;

import com.example.anchor.model.Artis;
import com.example.anchor.model.DTO.ArtistForm;
import com.example.anchor.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ArtistJdbc implements ArtistRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Override
    public List<Artis> getArtisList() {
        String sql = "SELECT * FROM artis ORDER BY namaartis";
        return jdbcTemplate.query(sql, this::mapRowToResult);
    }

    @Override
    public Artis getArtisById(int idartis) {
        String sql = "SELECT * FROM artis WHERE idartis = ?";
        return jdbcTemplate.queryForObject(sql, this::mapRowToResult, idartis);
    }

    @Override
    public void addArtis(ArtistForm artis) throws IOException {
        String sql = "INSERT INTO artis (namaartis, bioartis, gambarartis) VALUES (?, ?, ?)";
        byte[] gambarBytes = null;

        if (artis.getGambarartis() != null && !artis.getGambarartis().isEmpty()) {
            gambarBytes = artis.getGambarartis().getBytes();
        }

        jdbcTemplate.update(sql,
                artis.getNamaartis(),
                artis.getBioartis(),
                gambarBytes 
        );
    }

    @Override
    public void updateNama(int idartis, String nama) {
        String sql = "UPDATE artis SET namaartis = ? WHERE idartis = ?";
        jdbcTemplate.update(sql, nama, idartis);
    }

    @Override
    public void updateBio(int idartis, String bio) {
        String sql = "UPDATE artis SET bioartis = ? WHERE idartis = ?";
        jdbcTemplate.update(sql, bio, idartis);
    }

    @Override
    public void updateGambar(int idartis, byte[] gambar) {
        String sql = "UPDATE artis SET gambarartis = ? WHERE idartis = ?";
        jdbcTemplate.update(sql, gambar, idartis);
    }

    @Override
    public void deleteArtis(int idartis) {
        String sql = "DELETE FROM artis WHERE idartis = ?";
        jdbcTemplate.update(sql, idartis);
    }

    private Artis mapRowToResult(ResultSet rs, int rownum) throws SQLException {
        return new Artis(
                rs.getInt("idartis"),
                rs.getString("namaartis"),
                rs.getString("bioartis"),
                rs.getBytes("gambarartis"),
                rs.getTimestamp("tanggalbuat").toLocalDateTime()
        );
    }
}