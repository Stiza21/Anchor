package com.example.anchor.repository.jdbc;

import com.example.anchor.model.Album;
import com.example.anchor.model.DTO.AlbumForm;
import com.example.anchor.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AlbumJdbc implements AlbumRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private Album mapRowToAlbum(ResultSet rs, int rowNum) throws SQLException {
        Album album = new Album();
        album.setIdAlbum(rs.getInt("idalbum"));
        album.setJudulAlbum(rs.getString("judulalbum"));
        album.setIdArtis(rs.getInt("idartis"));
        album.setTanggalrilis(rs.getDate("tanggalrilis").toLocalDate());
        album.setSampulAlbum(rs.getBytes("sampulalbum"));
        album.setTanggalBuat(rs.getTimestamp("tanggalbuat").toLocalDateTime());
        album.setNamaartis(rs.getString("namaartis"));
        return album;
    }

    @Override
    public List<Album> getAlbumList() {
        String sql = "SELECT * FROM album JOIN artis ON album.idartis = artis.idartis  ORDER BY judulalbum";
        return jdbcTemplate.query(sql, this::mapRowToAlbum);
    }


    @Override
    public Album getAlbumById(int id) {
        String sql = "SELECT * FROM album JOIN artis ON album.idartis = artis.idartis WHERE album.idalbum = ?";
        return jdbcTemplate.queryForObject(sql, this::mapRowToAlbum, id);
    }


    @Override
    public List<Album> getAlbumsByArtisId(int idArtis) {
        String sql = "SELECT * FROM album JOIN artis ON album.idartis = artis.idartis WHERE artis.idartis = ? ORDER BY tanggalrilis DESC";
        return jdbcTemplate.query(sql, this::mapRowToAlbum, idArtis);
    }

    @Override
    public void addAlbum(AlbumForm album) throws IOException {
        String sql = "INSERT INTO album (judulAlbum, idArtis, tanggalrilis, sampulAlbum) VALUES (?, ?, ?, ?)";

        byte[] gambarBytes = null;

        if (album.getSampulAlbum() != null && !album.getSampulAlbum().isEmpty()) {
            gambarBytes = album.getSampulAlbum().getBytes();
        }

        jdbcTemplate.update(sql,
                album.getJudulAlbum(),
                album.getIdArtis(),
                album.getTanggalRilis(),
                gambarBytes
        );
    }

    @Override
    public void updateJudul(int id, String judul) {
        String sql = "UPDATE album SET judulAlbum = ? WHERE idAlbum = ?";
        jdbcTemplate.update(sql, judul, id);
    }

    @Override
    public void updateSampul(int id, byte[] sampul) {
        String sql = "UPDATE album SET sampulAlbum = ? WHERE idAlbum = ?";
        jdbcTemplate.update(sql, sampul, id);
    }

    @Override
    public void deleteAlbum(int id) {
        String sql = "DELETE FROM album WHERE idalbum = ?";
        jdbcTemplate.update(sql, id);
    }
}