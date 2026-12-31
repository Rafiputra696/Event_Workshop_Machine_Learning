USE db_event_workshop;

INSERT INTO users (username, password_hash, nama_lengkap, role) VALUES
('admin', '$2a$10$pchd2tuxc11Il/gUo9K81OyjyAy4c7K7j7p/AaTkItuCgg0z2Dr5a', 'Admin Demo', 'ADMIN'),
('pimpinan', '$2a$10$wxfwdIDXVNHQojLXDvX0v.rRlQo/zHJQVtu8x.xB6KSudop4dyYpK', 'Pimpinan Demo', 'PIMPINAN');

INSERT INTO sesi_workshop (id_sesi, judul_sesi, sumber_sesi, jadwal, harga_dasar, kuota_total, sisa_kuota, jam_mulai, jam_selesai, status_sesi) VALUES
('SWD01', 'Demo Workshop Java', 'Pemateri Demo A', CURDATE() + INTERVAL 7 DAY, 100000, 20, 18, '09:00:00', '12:00:00', 'AKTIF'),
('SWD02', 'Demo Workshop Selesai', 'Pemateri Demo B', CURDATE() - INTERVAL 7 DAY, 100000, 10, 9, '09:00:00', '12:00:00', 'AKTIF'),
('SWD03', 'Demo Workshop Arsip', 'Pemateri Demo C', CURDATE() + INTERVAL 10 DAY, 100000, 10, 10, '13:00:00', '15:00:00', 'ARSIP');

INSERT INTO peserta (nama_peserta, kontak, tipe_peserta) VALUES ('Demo Umum', '0800000001', 'Umum');
SET @umum = LAST_INSERT_ID();
INSERT INTO peserta (nama_peserta, kontak, tipe_peserta) VALUES ('Demo Mahasiswa', '0800000002', 'Mahasiswa');
SET @mahasiswa = LAST_INSERT_ID();
INSERT INTO peserta (nama_peserta, kontak, tipe_peserta) VALUES ('Demo VIP', '0800000003', 'VIP');
SET @vip = LAST_INSERT_ID();

INSERT INTO pendaftaran (id_sesi, id_peserta, jumlah_tiket, total_tagihan, batas_bayar, harga_dasar_saat_daftar, tipe_saat_daftar) VALUES
('SWD01', @umum, 1, 100000, NOW() + INTERVAL 10 MINUTE, 100000, 'Umum'),
('SWD01', @mahasiswa, 1, 80000, NOW() - INTERVAL 5 MINUTE, 100000, 'Mahasiswa');

INSERT INTO pendaftaran (id_sesi, id_peserta, jumlah_tiket, total_tagihan, status, tanggal_daftar, batas_bayar, harga_dasar_saat_daftar, tipe_saat_daftar) VALUES
('SWD02', @vip, 1, 150000, 'LUNAS', NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 9 DAY, 100000, 'VIP');
INSERT INTO pembayaran (id_pendaftaran, metode_bayar, nominal_bayar, tanggal_bayar) VALUES
(LAST_INSERT_ID(), 'Transfer', 150000, NOW() - INTERVAL 10 DAY);