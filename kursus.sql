-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 01 Des 2025 pada 15.06
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `kursus`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `instruktur`
--

CREATE TABLE `instruktur` (
  `password` varchar(255) DEFAULT NULL,
  `spesialisasi` varchar(255) DEFAULT NULL,
  `username` varchar(255) DEFAULT NULL,
  `id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `instruktur`
--

INSERT INTO `instruktur` (`password`, `spesialisasi`, `username`, `id`) VALUES
('123', 'Perkantoran', 'Pak Syaukany', 'I001'),
('1234', 'Perkotaan', 'Bu Ayu', 'I002'),
('12345', 'Perdesaan', 'Pak Aiken', 'I003'),
('12345678', 'Perdesaan', 'Pak Justin', 'I004');

-- --------------------------------------------------------

--
-- Struktur dari tabel `manual`
--

CREATE TABLE `manual` (
  `jenis_kopling` varchar(255) DEFAULT NULL,
  `jumlah_gigi` int(11) DEFAULT NULL,
  `plat_nomor` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `manual`
--

INSERT INTO `manual` (`jenis_kopling`, `jumlah_gigi`, `plat_nomor`) VALUES
('Basah', 6, 'B 3170 BSK');

-- --------------------------------------------------------

--
-- Struktur dari tabel `matic`
--

CREATE TABLE `matic` (
  `mode_berkendara` varchar(255) DEFAULT NULL,
  `plat_nomor` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `matic`
--

INSERT INTO `matic` (`mode_berkendara`, `plat_nomor`) VALUES
('Sport', 'B 5871 BAJ');

-- --------------------------------------------------------

--
-- Struktur dari tabel `mobil`
--

CREATE TABLE `mobil` (
  `plat_nomor` varchar(255) NOT NULL,
  `merk` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `mobil`
--

INSERT INTO `mobil` (`plat_nomor`, `merk`) VALUES
('B 3170 BSK', 'BMW'),
('B 5871 BAJ', 'BYD');

-- --------------------------------------------------------

--
-- Struktur dari tabel `murid`
--

CREATE TABLE `murid` (
  `alamat` varchar(255) DEFAULT NULL,
  `id` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `murid`
--

INSERT INTO `murid` (`alamat`, `id`) VALUES
('Jl. Melati No. 2', 'M001'),
('Jl. Melati No. 6', 'M002'),
('Jl. Kebon Jeruk No. 5', 'M003');

-- --------------------------------------------------------

--
-- Struktur dari tabel `person`
--

CREATE TABLE `person` (
  `id` varchar(255) NOT NULL,
  `nama` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `person`
--

INSERT INTO `person` (`id`, `nama`, `role`) VALUES
('I001', 'Pak Syaukany', 'Instruktur'),
('I002', 'Bu Ayu', 'Instruktur'),
('I003', 'Pak Aiken', 'Instruktur'),
('I004', 'Justin', 'Instruktur'),
('M001', 'Lateef', 'Murid'),
('M002', 'Ahmad', 'Murid'),
('M003', 'Abang', 'Murid');

-- --------------------------------------------------------

--
-- Struktur dari tabel `transaksi`
--

CREATE TABLE `transaksi` (
  `id_transaksi` varchar(255) NOT NULL,
  `biaya` double DEFAULT NULL,
  `jadwal` varchar(255) DEFAULT NULL,
  `instruktur_id` varchar(255) DEFAULT NULL,
  `mobil_id` varchar(255) DEFAULT NULL,
  `murid_id` varchar(255) DEFAULT NULL,
  `plat_nomor` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `transaksi`
--

INSERT INTO `transaksi` (`id_transaksi`, `biaya`, `jadwal`, `instruktur_id`, `mobil_id`, `murid_id`, `plat_nomor`) VALUES
('T001', 200000, '2025-11-24T16:02', 'I001', 'B 5871 BAJ', 'M001', NULL);

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `instruktur`
--
ALTER TABLE `instruktur`
  ADD PRIMARY KEY (`id`);

--
-- Indeks untuk tabel `manual`
--
ALTER TABLE `manual`
  ADD PRIMARY KEY (`plat_nomor`);

--
-- Indeks untuk tabel `matic`
--
ALTER TABLE `matic`
  ADD PRIMARY KEY (`plat_nomor`);

--
-- Indeks untuk tabel `mobil`
--
ALTER TABLE `mobil`
  ADD PRIMARY KEY (`plat_nomor`);

--
-- Indeks untuk tabel `murid`
--
ALTER TABLE `murid`
  ADD PRIMARY KEY (`id`);

--
-- Indeks untuk tabel `person`
--
ALTER TABLE `person`
  ADD PRIMARY KEY (`id`);

--
-- Indeks untuk tabel `transaksi`
--
ALTER TABLE `transaksi`
  ADD PRIMARY KEY (`id_transaksi`),
  ADD KEY `FKpeik8hp4v1fke29leghs7p8w` (`instruktur_id`),
  ADD KEY `FKpi8qoecr209e36jg9xthvyeet` (`mobil_id`),
  ADD KEY `FKjlsqi2feecaunxg0r5pcjh90t` (`murid_id`),
  ADD KEY `FK46ak4yq9xiqt2nfgwveh5p747` (`plat_nomor`);

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `instruktur`
--
ALTER TABLE `instruktur`
  ADD CONSTRAINT `FK1mumsi6pfvtysdnu1ohakafux` FOREIGN KEY (`id`) REFERENCES `person` (`id`);

--
-- Ketidakleluasaan untuk tabel `manual`
--
ALTER TABLE `manual`
  ADD CONSTRAINT `FKoqpx3n2vu0i5re5m6p34eixig` FOREIGN KEY (`plat_nomor`) REFERENCES `mobil` (`plat_nomor`);

--
-- Ketidakleluasaan untuk tabel `matic`
--
ALTER TABLE `matic`
  ADD CONSTRAINT `FK5u638fdvq6v01pmftrwurlbht` FOREIGN KEY (`plat_nomor`) REFERENCES `mobil` (`plat_nomor`);

--
-- Ketidakleluasaan untuk tabel `murid`
--
ALTER TABLE `murid`
  ADD CONSTRAINT `FKslm98d19apmqfqayvn1yii1qt` FOREIGN KEY (`id`) REFERENCES `person` (`id`);

--
-- Ketidakleluasaan untuk tabel `transaksi`
--
ALTER TABLE `transaksi`
  ADD CONSTRAINT `FK46ak4yq9xiqt2nfgwveh5p747` FOREIGN KEY (`plat_nomor`) REFERENCES `mobil` (`plat_nomor`),
  ADD CONSTRAINT `FKjlsqi2feecaunxg0r5pcjh90t` FOREIGN KEY (`murid_id`) REFERENCES `murid` (`id`),
  ADD CONSTRAINT `FKpeik8hp4v1fke29leghs7p8w` FOREIGN KEY (`instruktur_id`) REFERENCES `instruktur` (`id`),
  ADD CONSTRAINT `FKpi8qoecr209e36jg9xthvyeet` FOREIGN KEY (`mobil_id`) REFERENCES `mobil` (`plat_nomor`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
