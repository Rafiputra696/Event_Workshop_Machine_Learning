CREATE DATABASE IF NOT EXISTS db_event_workshop;
USE db_event_workshop;

CREATE TABLE sesi_workshop (
    id_sesi VARCHAR(20) PRIMARY KEY,
    judul_sesi VARCHAR(150) NOT NULL,
    sumber_sesi VARCHAR(100),
    jadwal DATE NOT NULL,
    harga_dasar DECIMAL(12,2) NOT NULL,
    kuota_total INT NOT NULL,
    sisa_kuota INT NOT NULL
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
    FOREIGN KEY (id_sesi) REFERENCES sesi_workshop(id_sesi),
    FOREIGN KEY (id_peserta) REFERENCES peserta(id_peserta)
);

CREATE TABLE pembayaran (
    id_pembayaran INT AUTO_INCREMENT PRIMARY KEY,
    id_pendaftaran INT NOT NULL UNIQUE,
    metode_bayar ENUM('Tunai','Transfer','QRIS') NOT NULL,
    nominal_bayar DECIMAL(12,2) NOT NULL,
    tanggal_bayar DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_pendaftaran) REFERENCES pendaftaran(id_pendaftaran)
);