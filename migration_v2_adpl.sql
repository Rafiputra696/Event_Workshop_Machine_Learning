USE db_event_workshop;

CREATE TABLE users (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    role ENUM('ADMIN','PIMPINAN') NOT NULL,
    aktif TINYINT(1) NOT NULL DEFAULT 1
);

CREATE TABLE audit_log (
    id_log INT AUTO_INCREMENT PRIMARY KEY,
    id_user INT NULL,
    aksi VARCHAR(50) NOT NULL,
    entitas VARCHAR(50) NOT NULL,
    id_referensi VARCHAR(20),
    keterangan VARCHAR(255),
    waktu DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_user) REFERENCES users(id_user)
);

ALTER TABLE sesi_workshop
    ADD COLUMN jam_mulai TIME NOT NULL DEFAULT '08:00:00',
    ADD COLUMN jam_selesai TIME NOT NULL DEFAULT '17:00:00',
    ADD COLUMN status_sesi ENUM('AKTIF','ARSIP') NOT NULL DEFAULT 'AKTIF';

ALTER TABLE pendaftaran
    ADD COLUMN batas_bayar DATETIME NULL,
    ADD COLUMN alasan_batal ENUM('MANUAL','KADALUARSA') NULL,
    ADD COLUMN harga_dasar_saat_daftar DECIMAL(12,2) NULL,
    ADD COLUMN tipe_saat_daftar ENUM('Umum','Mahasiswa','VIP') NULL,
    ADD COLUMN diskon_persen DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    ADD COLUMN id_user INT NULL,
    ADD INDEX idx_status_batas (status, batas_bayar),
    ADD FOREIGN KEY (id_user) REFERENCES users(id_user);

SET SQL_SAFE_UPDATES = 0;
UPDATE pendaftaran d JOIN sesi_workshop s ON s.id_sesi = d.id_sesi
SET d.batas_bayar = LEAST(
    IF(d.status = 'MENUNGGU_BAYAR', NOW(), d.tanggal_daftar) + INTERVAL 24 HOUR,
    TIMESTAMP(s.jadwal, s.jam_mulai));
SET SQL_SAFE_UPDATES = 1;

ALTER TABLE pendaftaran
    MODIFY batas_bayar DATETIME NOT NULL DEFAULT (CURRENT_TIMESTAMP + INTERVAL 24 HOUR);

ALTER TABLE pembayaran
    ADD COLUMN kembalian DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    ADD COLUMN diterima_oleh INT NULL,
    ADD FOREIGN KEY (diterima_oleh) REFERENCES users(id_user);