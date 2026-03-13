-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Mar 13, 2026 at 11:30 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `qlsv`
--

-- --------------------------------------------------------

--
-- Table structure for table `sinhvien`
--

CREATE TABLE `sinhvien` (
  `MSV` varchar(10) NOT NULL,
  `hoTen` varchar(100) NOT NULL,
  `ngaySinh` date NOT NULL,
  `nganhDT` varchar(10) NOT NULL,
  `diemTB` double NOT NULL,
  `lopSH` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `sinhvien`
--

INSERT INTO `sinhvien` (`MSV`, `hoTen`, `ngaySinh`, `nganhDT`, `diemTB`, `lopSH`) VALUES
('4551050309', 'Nhân Đơn', '2003-11-05', 'CNTT', 8.25, 'CNTT46E'),
('4551050579', 'Võ Minh Trí', '2004-12-03', 'CNTT', 9.5, 'CNTT46B'),
('4551053322', 'Bảo', '2004-09-08', 'CNTT', 8.8, 'CNTT46E'),
('4551054402', 'Phút', '2005-08-05', 'CNTT', 7.78, 'CNTT46B'),
('4551054422', 'Siuu', '2005-03-05', 'CNTT', 7.2, 'CNTT46B'),
('4551090303', 'Tuân', '2005-07-13', 'KTPM', 6, 'CNTT46B'),
('4551090553', 'Đào', '2003-02-22', 'KTPM', 6.36, 'CNTT46B'),
('4551090944', 'Nhơn', '2003-10-21', 'KTPM', 6, 'CNTT46A'),
('4551090999', 'Mạnh', '2006-10-21', 'KTPM', 4.34, 'CNTT46A'),
('4551095544', 'Nhàn', '2005-04-05', 'KTPM', 6.76, 'CNTT46A');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `sinhvien`
--
ALTER TABLE `sinhvien`
  ADD PRIMARY KEY (`MSV`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
