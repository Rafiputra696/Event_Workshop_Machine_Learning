CREATE DATABASE IF NOT EXISTS db_event_workshop;
USE db_event_workshop;

CREATE TABLE users (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    role ENUM('ADMIN','PIMPINAN') NOT NULL,
    aktif TINYINT(1) NOT NULL DEFAULT 1
);

CREATE TABLE sesi_workshop (
    id_sesi VARCHAR(20) PRIMARY KEY,
    judul_sesi VARCHAR(150) NOT NULL,
    sumber_sesi VARCHAR(100),
    jadwal DATE NOT NULL,
    harga_dasar DECIMAL(12,2) NOT NULL,
    kuota_total INT NOT NULL,
    sisa_kuota INT NOT NULL,
    jam_mulai TIME NOT NULL DEFAULT '08:00:00',
    jam_selesai TIME NOT NULL DEFAULT '17:00:00',
    status_sesi ENUM('AKTIF','ARSIP') NOT NULL DEFAULT 'AKTIF'
);

CREATE TABLE peserta (
    id_peserta INT AUTO_INCREMENT PRIMARY KEY,
    nama_peserta VARCHAR(100) NOT NULL,
    kontak VARCHAR(100) NOT NULL,
    tipe_peserta ENUM('Umum','Mahasiswa','VIP') NOT NULL DEFAULT 'Umum'
);

CREATE TABLE pendaftaran (
    id_pendaftaran INT AUTO_INCREMENT PRIMARY KEY,
    id_sesi VARCHAR(20) NOT NULL,
    id_peserta INT NOT NULL,
    jumlah_tiket INT NOT NULL DEFAULT 1,
    total_tagihan DECIMAL(12,2) NOT NULL,
    status ENUM('MENUNGGU_BAYAR','LUNAS','BATAL') NOT NULL DEFAULT 'MENUNGGU_BAYAR',
    tanggal_daftar DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    batas_bayar DATETIME NOT NULL DEFAULT (CURRENT_TIMESTAMP + INTERVAL 24 HOUR),
    alasan_batal ENUM('MANUAL','KADALUARSA') NULL,
    harga_dasar_saat_daftar DECIMAL(12,2) NULL,
    tipe_saat_daftar ENUM('Umum','Mahasiswa','VIP') NULL,
    diskon_persen DECIMAL(5,2) NOT NULL DEFAULT 0.00,
    id_user INT NULL,
    INDEX idx_status_batas (status, batas_bayar),
    FOREIGN KEY (id_user) REFERENCES users(id_user),
    FOREIGN KEY (id_sesi) REFERENCES sesi_workshop(id_sesi),
    FOREIGN KEY (id_peserta) REFERENCES peserta(id_peserta)
);

CREATE TABLE pembayaran (
    id_pembayaran INT AUTO_INCREMENT PRIMARY KEY,
    id_pendaftaran INT NOT NULL UNIQUE,
    metode_bayar ENUM('Tunai','Transfer','QRIS') NOT NULL,
    nominal_bayar DECIMAL(12,2) NOT NULL,
    tanggal_bayar DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    kembalian DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    diterima_oleh INT NULL,
    FOREIGN KEY (diterima_oleh) REFERENCES users(id_user),
    FOREIGN KEY (id_pendaftaran) REFERENCES pendaftaran(id_pendaftaran)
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