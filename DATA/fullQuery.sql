-- Drop tables if exists
CREATE EXTENSION IF NOT EXISTS pg_trgm;
DROP TABLE IF EXISTS koleksi_lagu CASCADE;
DROP TABLE IF EXISTS koleksi CASCADE;
DROP TABLE IF EXISTS lagu CASCADE;
DROP TABLE IF EXISTS album CASCADE;
DROP TABLE IF EXISTS artis CASCADE;
DROP TABLE IF EXISTS pengguna CASCADE;


CREATE TABLE pengguna
(
    idPengguna  SERIAL PRIMARY KEY,
    email       VARCHAR(255) UNIQUE NOT NULL,
    nama        VARCHAR(255)        NOT NULL,
    password    VARCHAR(255)        NOT NULL,
    peran       VARCHAR(20)         NOT NULL DEFAULT 'member',
    tanggalBuat TIMESTAMP                    DEFAULT CURRENT_TIMESTAMP
);

---

-- Tabel Artis
CREATE TABLE artis
(
    idArtis     SERIAL PRIMARY KEY,
    namaArtis   VARCHAR(255) NOT NULL,
    bioArtis    TEXT,
    gambarArtis BYTEA        DEFAULT NULL,
    tanggalBuat TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);

---

-- Tabel Album
CREATE TABLE album
(
    idAlbum      SERIAL PRIMARY KEY,
    judulAlbum   VARCHAR(255) NOT NULL,
    idArtis      INTEGER      NOT NULL,
    tanggalrilis DATE         NOT NULL DEFAULT CURRENT_DATE,
    sampulAlbum  BYTEA        DEFAULT NULL,
    tanggalBuat  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idArtis) REFERENCES artis (idArtis) ON DELETE CASCADE
);

---

-- Tabel Lagu
CREATE TABLE lagu
(
    idLagu       SERIAL PRIMARY KEY,
    judulLagu    VARCHAR(255) NOT NULL,
    idAlbum      INTEGER      NOT NULL,
    durasi       INTEGER,
    gambarLagu   BYTEA        DEFAULT NULL,
    tanggalrilis DATE         NOT NULL DEFAULT CURRENT_DATE,
    tanggalBuat  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idAlbum) REFERENCES album (idAlbum) ON DELETE CASCADE
);

---

-- Tabel Koleksi
CREATE TABLE koleksi
(
    idKoleksi   SERIAL PRIMARY KEY,
    idPengguna  INTEGER      NOT NULL,
    namaKoleksi VARCHAR(255) NOT NULL,
    isFavorit   BOOLEAN      DEFAULT FALSE,
    tanggalBuat TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idPengguna) REFERENCES pengguna (idPengguna) ON DELETE CASCADE
);

---

-- Tabel Koleksi Lagu
CREATE TABLE koleksi_lagu
(
    idKoleksiLagu SERIAL PRIMARY KEY,
    idKoleksi     INTEGER   NOT NULL,
    idLagu        INTEGER   NOT NULL,
    tanggalTambah TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idKoleksi) REFERENCES koleksi (idKoleksi) ON DELETE CASCADE,
    FOREIGN KEY (idLagu) REFERENCES lagu (idLagu) ON DELETE CASCADE
);

INSERT into pengguna(email, nama, password, peran) VALUES
                                                       ('a@gmail.com', 'aa', '$2a$12$PcySd2Z/WkoY3kbAVYqvXOKtXpORiyb9lADYZePzttogsHs3g7P22', 'admin'),
                                                       ( 'admin@gmail.com', 'JohnAdmin', '$2a$12$fbdJF60o90IKv4KzbhQnmO4QlRm9QbzcGOxnfHeLzFfa1EnZR1Qcu', 'admin'),
                                                       ( 'm@gmail.com', 'mm', '$2a$12$jzUOmrtJpEPCIX/ihPi4d.psjuPTYSkXKVc6O8j55TiNpazERCoQG', 'member'),
                                                       ( 'member@gmail.com', 'JohnMember', '$2a$12$9jOrn8ismqH7DhopUb8u8OAChW00Xg/b.fN6lOUVk33h.uPIzbNlm', 'member'),
                                                       ('admin@admin.com','admin','$2a$10$CYaFZ8NELdMOZQjKqQkEBuS5I5Gwt8N9oqItpsU8piYfgqs9n2uum','admin'),
                                                       ('member@member.com','member','$2a$10$LftpsXwZQsGyy6bjfOYE0ukuRGNp7U.qruhRk2pcyUhME7qYuB/36','member');

INSERT INTO artis ( namaArtis, bioArtis) VALUES
                                             ('The Beatles', 'Legendary British rock band'),
                                             ('Queen', 'British rock band formed in London'),
                                             ('Ed Sheeran', 'English singer-songwriter'),
                                             ('Taylor Swift', 'American singer-songwriter known for narrative songwriting'),
                                             ('BTS', 'South Korean boy band formed in Seoul'),
                                             ('Billie Eilish', 'American singer-songwriter known for atmospheric pop'),
                                             ('Adele', 'English singer-songwriter known for powerful vocals'),
                                             ('Drake', 'Canadian rapper, singer, and actor'),
                                             ('Beyoncé', 'American singer, songwriter, and actress'),
                                             ( 'Bruno Mars', 'American singer, songwriter, and record producer'),
                                             ( 'Coldplay', 'British rock band formed in London');

INSERT INTO album (judulAlbum, idArtis, tanggalrilis, sampulAlbum) VALUES
                                                                       ('Abbey Road', 1, '2025-03-15', NULL),
                                                                       ('A Night at the Opera', 2, '2025-07-22', NULL),
                                                                       ('Divide', 3, '2025-01-08', NULL),
                                                                       ('Sgt. Pepper''s Lonely Hearts Club Band', 1, '2025-06-01', NULL),
                                                                       ('Revolver', 1, '2025-09-12', NULL),
                                                                       ('1989', 4, '2025-10-27', NULL),
                                                                       ('A Day at the Races', 2, '2025-12-18', NULL),
                                                                       ('BE', 5, '2025-02-14', NULL),
                                                                       ('Happier Than Ever', 6, '2025-08-05', NULL),
                                                                       ('Scorpion', 8, '2025-04-30', NULL),
                                                                       ('21', 7, '2025-11-19', NULL);


INSERT INTO lagu (judulLagu, idAlbum, durasi, tanggalrilis) VALUES
-- Abbey Road (Album 1) - The Beatles
('Come Together', 1, 259, '2025-03-15'),
('Something', 1, 182, '2025-03-15'),
('Here Comes the Sun', 1, 185, '2025-03-15'),

-- A Night at the Opera (Album 2) - Queen
('Bohemian Rhapsody', 2, 354, '2025-07-22'),
('You''re My Best Friend', 2, 170, '2025-07-22'),
('Love of My Life', 2, 217, '2025-07-22'),

-- Divide (Album 3) - Ed Sheeran
('Shape of You', 3, 233, '2025-01-08'),
('Perfect', 3, 263, '2025-01-08'),
('Castle on the Hill', 3, 261, '2025-01-08'),

-- Sgt. Pepper's Lonely Hearts Club Band (Album 4) - The Beatles
('Lucy in the Sky with Diamonds', 4, 207, '2025-06-01'),
('A Day in the Life', 4, 337, '2025-06-01'),
('With a Little Help from My Friends', 4, 164, '2025-06-01'),

-- Revolver (Album 5) - The Beatles
('Eleanor Rigby', 5, 125, '2025-09-12'),
('Yellow Submarine', 5, 158, '2025-09-12'),
('Here, There and Everywhere', 5, 144, '2025-09-12'),

-- 1989 (Album 6) - Taylor Swift
('Shake It Off', 6, 219, '2025-10-27'),
('Blank Space', 6, 231, '2025-10-27'),
('Style', 6, 231, '2025-10-27'),

-- A Day at the Races (Album 7) - Queen
('Somebody to Love', 7, 296, '2025-12-18'),
('Tie Your Mother Down', 7, 287, '2025-12-18'),

-- BE (Album 8) - BTS
('Life Goes On', 8, 207, '2025-02-14'),
('Dynamite', 8, 199, '2025-02-14'),
('Blue & Grey', 8, 254, '2025-02-14'),

-- Happier Than Ever (Album 9) - Billie Eilish
('Happier Than Ever', 9, 298, '2025-08-05'),
('Therefore I Am', 9, 154, '2025-08-05'),
('My Future', 9, 210, '2025-08-05'),

-- Scorpion (Album 10) - Drake
('God''s Plan', 10, 198, '2025-04-30'),
('In My Feelings', 10, 217, '2025-04-30'),
('Nonstop', 10, 238, '2025-04-30'),

-- 21 (Album 11) - Adele
('Rolling in the Deep', 11, 228, '2025-11-19'),
('Someone Like You', 11, 285, '2025-11-19'),
('Set Fire to the Rain', 11, 242, '2025-11-19');

-- ========================================
-- KOLEKSI UNTUK MEMBER USERS (8-15 Des 2025)
-- Member IDs: 3 (m@gmail.com), 4 (member@gmail.com), 6 (member@member.com)
-- ========================================

-- 8 DESEMBER 2025
-- Koleksi untuk m@gmail.com (idPengguna = 3)
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (3, 'My Favorites', TRUE, '2025-12-08 09:15:00'),
                                                                          (3, 'Workout Mix', FALSE, '2025-12-08 10:30:00'),
                                                                          (3, 'Chill Vibes', FALSE, '2025-12-08 14:20:00');

-- Koleksi untuk member@gmail.com (idPengguna = 4)
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (4, 'Daily Playlist', TRUE, '2025-12-08 08:00:00'),
                                                                          (4, 'Study Session', FALSE, '2025-12-08 11:45:00');

-- 9 DESEMBER 2025
-- Koleksi untuk member@member.com (idPengguna = 6)
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (6, 'Rock Legends', FALSE, '2025-12-09 07:30:00'),
                                                                          (6, 'Best of 2025', TRUE, '2025-12-09 13:15:00'),
                                                                          (6, 'Party Hits', FALSE, '2025-12-09 18:45:00');

-- 10 DESEMBER 2025
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (3, 'Morning Boost', FALSE, '2025-12-10 06:30:00'),
                                                                          (4, 'Evening Relaxation', FALSE, '2025-12-10 19:20:00');

-- 11 DESEMBER 2025
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (6, 'Road Trip', FALSE, '2025-12-11 10:00:00'),
                                                                          (3, 'Pop Hits', FALSE, '2025-12-11 15:30:00');

-- 12 DESEMBER 2025
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (4, 'K-Pop Favorites', FALSE, '2025-12-12 12:00:00'),
                                                                          (6, 'Classic Rock', FALSE, '2025-12-12 16:45:00');

-- 13 DESEMBER 2025
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (3, 'Focus Music', FALSE, '2025-12-13 09:00:00'),
                                                                          (4, 'Weekend Vibes', FALSE, '2025-12-13 14:30:00');

-- 14 DESEMBER 2025
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (6, 'Love Songs', TRUE, '2025-12-14 11:20:00'),
                                                                          (3, 'Acoustic Sessions', FALSE, '2025-12-14 17:00:00');

-- 15 DESEMBER 2025
INSERT INTO koleksi (idPengguna, namaKoleksi, isFavorit, tanggalBuat) VALUES
                                                                          (4, 'Hip Hop Mix', FALSE, '2025-12-15 08:45:00'),
                                                                          (6, 'Throwback Playlist', FALSE, '2025-12-15 13:30:00');
-- ========================================
-- DUMMY DATA UNTUK TABEL koleksi_lagu
-- Rentang tanggalTambah: 8 Desember 2025 s.d. 15 Desember 2025
-- ========================================

INSERT INTO koleksi_lagu (idKoleksi, idLagu, tanggalTambah) VALUES
-- Koleksi 1: My Favorites (idPengguna: 3, 2025-12-08 09:15:00)
(1, 4, '2025-12-08 09:16:00'), -- Bohemian Rhapsody
(1, 8, '2025-12-08 09:17:30'), -- Perfect
(1, 23, '2025-12-08 09:19:00'), -- Dynamite
(1, 31, '2025-12-08 09:21:00'), -- Rolling in the Deep

-- Koleksi 2: Workout Mix (idPengguna: 3, 2025-12-08 10:30:00)
(2, 7, '2025-12-08 10:31:00'), -- Shape of You
(2, 16, '2025-12-08 10:32:00'), -- Shake It Off
(2, 29, '2025-12-08 10:33:30'), -- God's Plan

-- Koleksi 3: Chill Vibes (idPengguna: 3, 2025-12-08 14:20:00)
(3, 3, '2025-12-08 14:21:00'), -- Here Comes the Sun
(3, 15, '2025-12-08 14:22:30'), -- Here, There and Everywhere
(3, 26, '2025-12-08 14:24:00'), -- My Future

-- Koleksi 4: Daily Playlist (idPengguna: 4, 2025-12-08 08:00:00)
(4, 1, '2025-12-08 08:01:00'), -- Come Together
(4, 6, '2025-12-08 08:02:30'), -- Love of My Life
(4, 17, '2025-12-08 08:04:00'), -- Blank Space
(4, 25, '2025-12-08 08:05:30'), -- Therefore I Am

-- Koleksi 5: Study Session (idPengguna: 4, 2025-12-08 11:45:00)
(5, 12, '2025-12-08 11:46:00'), -- With a Little Help from My Friends
(5, 32, '2025-12-08 11:47:30'), -- Someone Like You
(5, 24, '2025-12-08 11:49:00'), -- Blue & Grey

-- Koleksi 6: Rock Legends (idPengguna: 6, 2025-12-09 07:30:00)
(6, 19, '2025-12-09 07:31:00'), -- Somebody to Love
(6, 2, '2025-12-09 07:32:30'), -- Something
(6, 10, '2025-12-09 07:34:00'), -- Lucy in the Sky with Diamonds

-- Koleksi 7: Best of 2025 (idPengguna: 6, 2025-12-09 13:15:00)
(7, 21, '2025-12-09 13:16:00'), -- Life Goes On
(7, 24, '2025-12-09 13:17:30'), -- Blue & Grey
(7, 27, '2025-12-09 13:19:00'), -- Happier Than Ever

-- Koleksi 8: Party Hits (idPengguna: 6, 2025-12-09 18:45:00)
(8, 20, '2025-12-09 18:46:00'), -- Tie Your Mother Down
(8, 16, '2025-12-09 18:47:30'), -- Shake It Off
(8, 30, '2025-12-09 18:49:00'), -- Nonstop

-- Koleksi 9: Morning Boost (idPengguna: 3, 2025-12-10 06:30:00)
(9, 9, '2025-12-10 06:31:00'), -- Castle on the Hill
(9, 29, '2025-12-10 06:32:30'), -- God's Plan
(9, 23, '2025-12-10 06:34:00'), -- Dynamite

-- Koleksi 10: Evening Relaxation (idPengguna: 4, 2025-12-10 19:20:00)
(10, 32, '2025-12-10 19:21:00'), -- Someone Like You
(10, 5, '2025-12-10 19:22:30'), -- You're My Best Friend
(10, 13, '2025-12-10 19:24:00'), -- Eleanor Rigby

-- Koleksi 11: Road Trip (idPengguna: 6, 2025-12-11 10:00:00)
(11, 14, '2025-12-11 10:01:00'), -- Yellow Submarine
(11, 18, '2025-12-11 10:02:30'), -- Style
(11, 28, '2025-12-11 10:04:00'), -- Therefore I Am

-- Koleksi 12: Pop Hits (idPengguna: 3, 2025-12-11 15:30:00)
(12, 17, '2025-12-11 15:31:00'), -- Blank Space
(12, 31, '2025-12-11 15:32:30'), -- Set Fire to the Rain
(12, 30, '2025-12-11 15:34:00'), -- Nonstop

-- Koleksi 13: K-Pop Favorites (idPengguna: 4, 2025-12-12 12:00:00)
(13, 21, '2025-12-12 12:01:00'), -- Life Goes On
(13, 23, '2025-12-12 12:02:30'), -- Dynamite
(13, 24, '2025-12-12 12:04:00'), -- Blue & Grey

-- Koleksi 14: Classic Rock (idPengguna: 6, 2025-12-12 16:45:00)
(14, 11, '2025-12-12 16:46:00'), -- A Day in the Life
(14, 4, '2025-12-12 16:47:30'), -- Bohemian Rhapsody
(14, 20, '2025-12-12 16:49:00'), -- Tie Your Mother Down

-- Koleksi 15: Focus Music (idPengguna: 3, 2025-12-13 09:00:00)
(15, 3, '2025-12-13 09:01:00'), -- Here Comes the Sun
(15, 26, '2025-12-13 09:02:30'), -- My Future
(15, 8, '2025-12-13 09:04:00'), -- Perfect

-- Koleksi 16: Weekend Vibes (idPengguna: 4, 2025-12-13 14:30:00)
(16, 7, '2025-12-13 14:31:00'), -- Shape of You
(16, 22, '2025-12-13 14:32:30'), -- Life Goes On
(16, 17, '2025-12-13 14:34:00'), -- Blank Space

-- Koleksi 17: Love Songs (idPengguna: 6, 2025-12-14 11:20:00)
(17, 6, '2025-12-14 11:21:00'), -- Love of My Life
(17, 32, '2025-12-14 11:22:30'), -- Someone Like You
(17, 15, '2025-12-14 11:24:00'), -- Here, There and Everywhere

-- Koleksi 18: Acoustic Sessions (idPengguna: 3, 2025-12-14 17:00:00)
(18, 5, '2025-12-14 17:01:00'), -- You're My Best Friend
(18, 31, '2025-12-14 17:02:30'), -- Rolling in the Deep
(18, 13, '2025-12-14 17:04:00'); -- Eleanor Rigby

-- Koleksi 19: Hip Hop Mix (idPengguna: 4, 2025-12-15 08:45:00)
INSERT INTO koleksi_lagu (idKoleksi, idLagu, tanggalTambah) VALUES
                                                                (19, 29, '2025-12-15 08:46:00'), -- God's Plan
                                                                (19, 30, '2025-12-15 08:47:30'), -- Nonstop
                                                                (19, 22, '2025-12-15 08:49:00'); -- Life Goes On

-- Koleksi 20: Throwback Playlist (idPengguna: 6, 2025-12-15 13:30:00)
INSERT INTO koleksi_lagu (idKoleksi, idLagu, tanggalTambah) VALUES
                                                                (20, 10, '2025-12-15 13:31:00'), -- Lucy in the Sky with Diamonds
                                                                (20, 19, '2025-12-15 13:32:30'), -- Somebody to Love
                                                                (20, 1, '2025-12-15 13:34:00'); -- Come Together



