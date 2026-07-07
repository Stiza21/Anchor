-- Drop tables if exists
DROP TABLE IF EXISTS koleksi_lagu CASCADE;
DROP TABLE IF EXISTS koleksi CASCADE;
DROP TABLE IF EXISTS lagu CASCADE;
DROP TABLE IF EXISTS album CASCADE;
DROP TABLE IF EXISTS artis CASCADE;
DROP TABLE IF EXISTS pengguna CASCADE;

---

-- Tabel Pengguna
CREATE TABLE pengguna
(
    idPengguna  SERIAL PRIMARY KEY,
    email       VARCHAR(255) UNIQUE NOT NULL,
    nama        VARCHAR(255)        NOT NULL,
    password    VARCHAR(255)        NOT NULL,
    peran       VARCHAR(20)         NOT NULL DEFAULT 'member', -- 'member' atau 'admin'
    tanggalBuat TIMESTAMP                    DEFAULT CURRENT_TIMESTAMP
);

---

-- Tabel Artis
CREATE TABLE artis
(
    idArtis     SERIAL PRIMARY KEY,
    namaArtis   VARCHAR(255) NOT NULL,
    bioArtis    TEXT,
    gambarArtis BYTEA,
    tanggalBuat TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

---

-- Tabel Album
CREATE TABLE album
(
    idAlbum     SERIAL PRIMARY KEY,
    judulAlbum  VARCHAR(255) NOT NULL,
    idArtis     INTEGER      NOT NULL,
    tahunRilis  INTEGER,
    sampulAlbum BYTEA,
    tanggalBuat TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idArtis) REFERENCES artis (idArtis) ON DELETE CASCADE
);

---

-- Tabel Lagu
CREATE TABLE lagu
(
    idLagu      SERIAL PRIMARY KEY,
    judulLagu   VARCHAR(255) NOT NULL,
    idAlbum     INTEGER      NOT NULL,
    durasi      INTEGER,
    gambarLagu  BYTEA,
    tanggalBuat TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idAlbum) REFERENCES album (idAlbum) ON DELETE CASCADE
);

---

-- Tabel Koleksi
CREATE TABLE koleksi
(
    idKoleksi   SERIAL PRIMARY KEY,
    idPengguna  INTEGER      NOT NULL,
    namaKoleksi VARCHAR(255) NOT NULL,
    isFavorit   BOOLEAN   DEFAULT FALSE,
    tanggalBuat TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idPengguna) REFERENCES pengguna (idPengguna) ON DELETE CASCADE
);

---

-- Tabel Koleksi Lagu
CREATE TABLE koleksi_lagu
(
    idKoleksiLagu SERIAL PRIMARY KEY,
    idKoleksi     INTEGER NOT NULL,
    idLagu        INTEGER NOT NULL,
    tanggalTambah TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idKoleksi) REFERENCES koleksi (idKoleksi) ON DELETE CASCADE,
    FOREIGN KEY (idLagu) REFERENCES lagu (idLagu) ON DELETE CASCADE
);