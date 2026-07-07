package com.example.anchor.repository.jdbc;

import com.example.anchor.model.DTO.LaguDTO;
import com.example.anchor.model.DTO.LaguForm;
import com.example.anchor.model.Lagu;
import com.example.anchor.repository.LaguRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class LaguJdbc implements LaguRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Lagu> getAllLagu() {
        String sql = "SELECT * FROM Lagu ORDER BY judulLagu";
        return jdbcTemplate.query(sql, this::mapRowToResult);
    }

    @Override
    public Lagu getLaguById(int idLagu) {
        String sql = "SELECT * FROM Lagu WHERE idLagu = ?";
        return jdbcTemplate.queryForObject(sql, this::mapRowToResult, idLagu);
    }

    @Override
    public List<LaguDTO> getAllLaguDTO() {
        String sql = """
            SELECT 
                l.idlagu,
                l.judullagu,
                l.idalbum,
                l.durasi,
                l.gambarlagu,
                l.tanggalrilis,
                l.tanggalbuat,
                al.judulalbum AS namaalbum,
                ar.namaartis,
                ar.idartis
            FROM lagu l
            LEFT JOIN album al ON l.idalbum = al.idalbum
            LEFT JOIN artis ar ON al.idartis = ar.idartis
            ORDER BY l.judullagu
        """;
        return jdbcTemplate.query(sql, this::mapRowToLaguDTO);
    }

    @Override
    public List<LaguDTO> getTopLaguMingguIni(int banyak, LocalDateTime awal, LocalDateTime  akhir) {
        String sql = """
                   SELECT
                       l.idLagu,
                       l.judulLagu,
                       l.idAlbum,
                       l.durasi,
                       l.tanggalRilis,
                       l.gambarLagu,
                       l.tanggalBuat,
                       ar.namaArtis,
                       al.judulAlbum AS namaAlbum,
                       ar.idArtis,
                       stat.jumlah_koleksi
                   FROM lagu l
                   JOIN (
                       SELECT
                           kl.idLagu,
                           COUNT(DISTINCT kl.idKoleksi) AS jumlah_koleksi
                       FROM koleksi_lagu kl
                       WHERE kl.tanggalTambah BETWEEN ? AND ?
                       GROUP BY kl.idLagu
                   ) stat ON l.idLagu = stat.idLagu
                   JOIN album al ON l.idAlbum = al.idAlbum
                   JOIN artis ar ON al.idArtis = ar.idArtis
                   ORDER BY stat.jumlah_koleksi DESC
                   LIMIT ?
                """;

        return jdbcTemplate.query(sql, this::mapRowToLaguDTOWithCount,awal,akhir,banyak);
    }



    @Override
    public List<LaguDTO> findSimilarSongs(String namaLagu, double batasanSkore, int limitJumlah) {
        String sql = """
        SELECT
            l.idlagu,
            l.judullagu,
            l.idalbum,
            l.durasi,
            l.gambarlagu,
            l.tanggalrilis,
            l.tanggalbuat,
            al.judulalbum AS namaalbum,
            ar.namaartis,
            ar.idartis,
            similarity(l.judullagu, ?) AS score
        FROM lagu l
        LEFT JOIN album al ON l.idalbum = al.idalbum
        LEFT JOIN artis ar ON al.idartis = ar.idartis
        WHERE similarity(l.judullagu, ?) > ?
        ORDER BY score DESC
        LIMIT ?
    """;
        return jdbcTemplate.query(
                sql,
                this::mapRowToLaguDTOWithSimilarity,
                namaLagu,
                namaLagu,
                batasanSkore,
                limitJumlah
        );
    }

    private LaguDTO mapRowToLaguDTOWithSimilarity(ResultSet rs, int rownum) throws SQLException {
        LaguDTO dto = new LaguDTO(
                rs.getInt("idlagu"),
                rs.getString("judullagu"),
                rs.getInt("idalbum"),
                rs.getInt("durasi"),
                rs.getDate("tanggalrilis").toLocalDate(),
                rs.getBytes("gambarlagu"),
                rs.getTimestamp("tanggalbuat").toLocalDateTime(),
                rs.getString("namaartis"),
                rs.getString("namaalbum"),
                rs.getInt("idartis")
        );

        return dto;
    }

    @Override
    public LaguDTO getLaguByIdDTO(int idLagu) {
        String sql = """
            SELECT 
                l.idlagu,
                l.judullagu,
                l.idalbum,
                l.durasi,
                l.gambarlagu,
                l.tanggalrilis,
                l.tanggalbuat,
                al.judulalbum AS namaalbum,
                ar.namaartis,
                ar.idartis
            FROM lagu l
            LEFT JOIN album al ON l.idalbum = al.idalbum
            LEFT JOIN artis ar ON al.idartis = ar.idartis
            WHERE l.idlagu = ?
        """;
        return jdbcTemplate.queryForObject(sql, this::mapRowToLaguDTO, idLagu);
    }

    @Override
    public List<Lagu> getLaguByName(String judulLagu) {
        String sql = "SELECT * FROM lagu WHERE judulLagu ILIKE ?";
        String keyword = "%" + judulLagu + "%";
        return jdbcTemplate.query(sql, this::mapRowToResult, keyword);
    }

    @Override
    public List<Lagu> getLaguByIdAlbum(int idAlbum) {
        String sql = "SELECT * FROM lagu WHERE idAlbum = ?";
        return jdbcTemplate.query(sql, this::mapRowToResult, idAlbum);
    }

    @Override
    public List<LaguDTO> getLaguByNamaDTO(String nama) {
        String sql = """
            SELECT 
                l.idlagu,
                l.judullagu,
                l.idalbum,
                l.durasi,
                l.gambarlagu,
                l.tanggalrilis,
                l.tanggalbuat,
                al.judulalbum AS namaalbum,
                ar.namaartis,
                ar.idartis
            FROM lagu l
            LEFT JOIN album al ON l.idalbum = al.idalbum
            LEFT JOIN artis ar ON al.idartis = ar.idartis
            WHERE l.judullagu ILIKE ? 
               OR ar.namaartis ILIKE ? 
               OR al.judulalbum ILIKE ?
            ORDER BY l.judullagu
        """;
        String keyword = "%" + nama + "%";
        return jdbcTemplate.query(sql, this::mapRowToLaguDTO, keyword, keyword, keyword);
    }

    @Override
    public List<LaguDTO> getLaguByArtisDTO(int idArtis) {
        String sql = """
            SELECT 
                l.idlagu,
                l.judullagu,
                l.idalbum,
                l.durasi,
                l.gambarlagu,
                l.tanggalrilis,
                l.tanggalbuat,
                al.judulalbum AS namaalbum,
                ar.namaartis,
                ar.idartis
            FROM lagu l
            LEFT JOIN album al ON l.idalbum = al.idalbum
            LEFT JOIN artis ar ON al.idartis = ar.idartis
            WHERE ar.idartis = ?
            ORDER BY l.judullagu
        """;
        return jdbcTemplate.query(sql, this::mapRowToLaguDTO, idArtis);
    }

    @Override
    public List<LaguDTO> getLaguByAlbumDTO(int idAlbum) {
        String sql = """
            SELECT 
                l.idlagu,
                l.judullagu,
                l.idalbum,
                l.durasi,
                l.gambarlagu,
                l.tanggalrilis,
                l.tanggalbuat,
                al.judulalbum AS namaalbum,
                ar.namaartis,
                ar.idartis
            FROM lagu l
            LEFT JOIN album al ON l.idalbum = al.idalbum
            LEFT JOIN artis ar ON al.idartis = ar.idartis
            WHERE l.idalbum = ?
            ORDER BY l.judullagu
        """;
        return jdbcTemplate.query(sql, this::mapRowToLaguDTO, idAlbum);
    }

    @Override
    public List<LaguDTO> getLaguByArtisAndAlbumDTO(int idArtis, int idAlbum) {
        String sql = """
            SELECT 
                l.idlagu,
                l.judullagu,
                l.idalbum,
                l.durasi,
                l.gambarlagu,
                l.tanggalrilis,
                l.tanggalbuat,
                al.judulalbum AS namaalbum,
                ar.namaartis,
                ar.idartis
            FROM lagu l
            LEFT JOIN album al ON l.idalbum = al.idalbum
            LEFT JOIN artis ar ON al.idartis = ar.idartis
            WHERE ar.idartis = ? AND l.idalbum = ?
            ORDER BY l.judullagu
        """;
        return jdbcTemplate.query(sql, this::mapRowToLaguDTO, idArtis, idAlbum);
    }

    @Override
    public void addLagu(LaguForm lagu) throws IOException {
        String sql = """
            INSERT INTO lagu (judulLagu, idAlbum, durasi, gambarLagu, tanggalrilis)
            VALUES (?, ?, ?, ?, ?)
        """;
        byte[] gambarBytes = null;

        if (lagu.getGambarLagu() != null && !lagu.getGambarLagu().isEmpty()) {
            gambarBytes = lagu.getGambarLagu().getBytes();
        }

        jdbcTemplate.update(sql,
                lagu.getJudulLagu(),
                lagu.getIdAlbum(),
                lagu.getDurasi(),
                gambarBytes,
                lagu.getTanggalRilis());
    }

    @Override
    public void deleteLaguFromAllKoleksi(int idLagu) {
        String sql = "DELETE FROM koleksi_lagu WHERE idlagu = ?";
        jdbcTemplate.update(sql, idLagu);
    }

    @Override
    public int getKoleksiCountByLagu(int idLagu) {
        String sql = "SELECT COUNT(*) FROM koleksi_lagu WHERE idlagu = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, idLagu);
    }

    @Override
    public void deleteLagu(int idLagu) {
        deleteLaguFromAllKoleksi(idLagu);
        String sql = "DELETE FROM lagu WHERE idLagu = ?";
        jdbcTemplate.update(sql, idLagu);
    }

    @Override
    public List<LaguDTO> getLaguByKoleksiDTO(int idKoleksi) {
        String sql = """
        SELECT 
            l.idlagu,
            l.judullagu,
            l.idalbum,
            l.durasi,
            l.gambarlagu,
            l.tanggalrilis,
            l.tanggalbuat,
            al.judulalbum AS namaalbum,
            ar.namaartis,
            ar.idartis
        FROM koleksi_lagu kl
        JOIN lagu l ON kl.idlagu = l.idlagu
        LEFT JOIN album al ON l.idalbum = al.idalbum
        LEFT JOIN artis ar ON al.idartis = ar.idartis
        WHERE kl.idkoleksi = ?
        ORDER BY kl.tanggaltambah DESC
    """;
        return jdbcTemplate.query(sql, this::mapRowToLaguDTO, idKoleksi);
    }

    private Lagu mapRowToResult(ResultSet rs, int rownum) throws SQLException {
        return new Lagu(
                rs.getInt("idLagu"),
                rs.getString("judulLagu"),
                rs.getInt("idAlbum"),
                rs.getInt("durasi"),
                rs.getDate("tanggalrilis").toLocalDate(),
                rs.getBytes("gambarLagu"),
                rs.getTimestamp("tanggalBuat").toLocalDateTime());
    }


    private LaguDTO mapRowToLaguDTO(ResultSet rs, int rownum) throws SQLException {
        return new LaguDTO(
                rs.getInt("idlagu"),
                rs.getString("judullagu"),
                rs.getInt("idalbum"),
                rs.getInt("durasi"),
                rs.getDate("tanggalrilis").toLocalDate(),
                rs.getBytes("gambarlagu"),
                rs.getTimestamp("tanggalbuat").toLocalDateTime(),
                rs.getString("namaartis"),
                rs.getString("namaalbum"),
                rs.getInt("idartis")
        );
    }

    private LaguDTO mapRowToLaguDTOWithCount(ResultSet rs, int rownum) throws SQLException {
        return new LaguDTO(
                rs.getInt("idlagu"),
                rs.getString("judullagu"),
                rs.getInt("idalbum"),
                rs.getInt("durasi"),
                rs.getDate("tanggalrilis").toLocalDate(),
                rs.getBytes("gambarlagu"),
                rs.getTimestamp("tanggalbuat").toLocalDateTime(),
                rs.getString("namaartis"),
                rs.getString("namaalbum"),
                rs.getInt("idartis"),
                rs.getInt("jumlah_koleksi")
        );
    }
}