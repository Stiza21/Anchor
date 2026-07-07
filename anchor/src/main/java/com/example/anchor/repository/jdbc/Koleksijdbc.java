package com.example.anchor.repository.jdbc;

import com.example.anchor.model.DTO.KoleksiForm;
import com.example.anchor.model.DTO.KoleksiLagu;
import com.example.anchor.model.Koleksi;
import com.example.anchor.repository.KoleksiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class Koleksijdbc implements KoleksiRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Koleksi> getKoleksiByIdPengguna(int idPengguna) {
        String sql = """
                SELECT 
                    k.idKoleksi,
                    k.idPengguna,
                    k.namaKoleksi,
                    k.isFavorit,
                    k.tanggalBuat,
                    l.gambarLagu,
                    COUNT(kl2.idLagu) as jumlahLagu
                FROM koleksi k
                LEFT JOIN LATERAL (
                    SELECT kl.idLagu
                    FROM koleksi_lagu kl
                    WHERE kl.idKoleksi = k.idKoleksi
                    ORDER BY kl.tanggalTambah DESC
                    LIMIT 1
                ) kl_first ON true
                LEFT JOIN lagu l ON l.idLagu = kl_first.idLagu
                LEFT JOIN koleksi_lagu kl2 ON kl2.idKoleksi = k.idKoleksi
                WHERE k.idPengguna = ?
                GROUP BY k.idKoleksi, k.idPengguna, k.namaKoleksi, k.isFavorit, k.tanggalBuat, l.gambarLagu
                ORDER BY k.tanggalBuat DESC
                """;
        return jdbcTemplate.query(sql, this::mapRowToKoleksi, idPengguna);
    }

    @Override
    public void addKoleksi(KoleksiForm koleksi) {
        String sql = """
                INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit)
                VALUES (?, ?, ?)
                """;

        jdbcTemplate.update(sql,
                koleksi.getIdPengguna(),
                koleksi.getNamaKoleksi(),
                koleksi.isFavorit());
    }

    @Override
    public void addFavKoleksi(int idKoleksi) {
        String sql = "UPDATE koleksi SET isFavorit = TRUE WHERE idKoleksi = ?";
        jdbcTemplate.update(sql, idKoleksi);
    }

    @Override
    public void deleteKoleksi(int idKoleksi) {
        String deleteRelasi = "DELETE FROM koleksi_lagu WHERE idKoleksi = ?";
        jdbcTemplate.update(deleteRelasi, idKoleksi);
        String sql = "DELETE FROM koleksi WHERE idKoleksi = ?";
        jdbcTemplate.update(sql, idKoleksi);
    }

    @Override
    public void addLaguToKoleksi(int idKoleksi, int idLagu) {
        String sql = """
                INSERT INTO koleksi_lagu (idKoleksi, idLagu)
                VALUES (?, ?)
                """;

        jdbcTemplate.update(sql, idKoleksi, idLagu);
    }

    @Override
    public void removeLaguFromKoleksi(int idKoleksi, int idLagu) {
        String sql = """
                DELETE FROM koleksi_lagu
                WHERE idKoleksi = ? AND idLagu = ?
                """;

        jdbcTemplate.update(sql, idKoleksi, idLagu);
    }

    @Override
    public Koleksi getKoleksiByIdKoleksi(int idKoleksi) {
        String sql = """
            SELECT 
                k.idKoleksi,
                k.idPengguna,
                k.namaKoleksi,
                k.isFavorit,
                k.tanggalBuat,
                l.gambarLagu,
                COUNT(kl2.idLagu) as jumlahLagu
            FROM koleksi k
            LEFT JOIN LATERAL (
                SELECT kl.idLagu
                FROM koleksi_lagu kl
                WHERE kl.idKoleksi = k.idKoleksi
                ORDER BY kl.tanggalTambah DESC
                LIMIT 1
            ) kl_first ON true
            LEFT JOIN lagu l ON l.idLagu = kl_first.idLagu
            LEFT JOIN koleksi_lagu kl2 ON kl2.idKoleksi = k.idKoleksi
            WHERE k.idKoleksi = ?
            GROUP BY k.idKoleksi, k.idPengguna, k.namaKoleksi, k.isFavorit, k.tanggalBuat, l.gambarLagu
            """;
        try {
            return jdbcTemplate.queryForObject(sql, this::mapRowToKoleksi, idKoleksi);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    private Koleksi mapRowToKoleksi(ResultSet rs, int rowNum) throws SQLException {
        return new Koleksi(
                rs.getInt("idKoleksi"),
                rs.getInt("idPengguna"),
                rs.getString("namaKoleksi"),
                rs.getBoolean("isFavorit"),
                rs.getBytes("gambarLagu"),
                rs.getInt("jumlahLagu"),
                rs.getTimestamp("tanggalBuat").toLocalDateTime()
        );
    }

    @Override
    public List<KoleksiLagu> getKoleksiLaguByPenggunaAndLagu(int idPengguna, int idLagu) {
        String sql = """
            SELECT 
                k.idKoleksi,
                k.namaKoleksi,
                CASE 
                    WHEN kl.idLagu IS NULL THEN TRUE 
                    ELSE FALSE 
                END as bisaTambah
            FROM koleksi k
            LEFT JOIN koleksi_lagu kl 
                ON kl.idKoleksi = k.idKoleksi 
                AND kl.idLagu = ?
            WHERE k.idPengguna = ?
            ORDER BY k.tanggalBuat DESC
            """;

        return jdbcTemplate.query(sql, this::mapRowToKoleksiLagu, idLagu, idPengguna);
    }

    private KoleksiLagu mapRowToKoleksiLagu(ResultSet rs, int rowNum) throws SQLException {
        return new KoleksiLagu(
                rs.getInt("idKoleksi"),
                rs.getString("namaKoleksi"),
                rs.getBoolean("bisaTambah")
        );
    }
}