-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 04, 2026 at 04:53 PM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.0.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `chanflow`
--

-- --------------------------------------------------------

--
-- Table structure for table `accounts`
--

CREATE TABLE `accounts` (
  `id` bigint(20) NOT NULL,
  `account_number` varchar(255) NOT NULL,
  `account_type` enum('CURRENT','SAVING') DEFAULT NULL,
  `active` bit(1) NOT NULL,
  `balance` decimal(38,2) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `accounts`
--

INSERT INTO `accounts` (`id`, `account_number`, `account_type`, `active`, `balance`, `created_at`, `updated_at`, `user_id`) VALUES
(1, 'CH100000001', 'SAVING', b'1', 1540000.00, '2026-07-03 16:58:51.000000', '2026-07-04 16:00:34.000000', 1),
(3, 'CH100000002', 'SAVING', b'1', 560000.00, '2026-07-04 00:05:29.000000', '2026-07-04 00:27:01.000000', 2),
(5, 'CH100000003', 'SAVING', b'1', 50000.00, '2026-07-04 02:33:41.000000', '2026-07-04 16:00:34.000000', 1),
(6, 'CH100000004', 'SAVING', b'1', 0.00, '2026-07-04 14:35:04.000000', '2026-07-04 14:35:04.000000', 2),
(7, 'CH100000005', 'SAVING', b'1', 0.00, '2026-07-04 15:17:05.000000', '2026-07-04 15:17:05.000000', 1);

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

CREATE TABLE `transactions` (
  `id` bigint(20) NOT NULL,
  `amount` decimal(38,2) NOT NULL,
  `balance_after` decimal(38,2) NOT NULL,
  `balance_before` decimal(38,2) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `reference_number` varchar(255) NOT NULL,
  `transaction_date` datetime(6) DEFAULT NULL,
  `transaction_type` enum('DEPOSIT','TRANSFER_IN','TRANSFER_OUT') DEFAULT NULL,
  `account_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `transactions`
--

INSERT INTO `transactions` (`id`, `amount`, `balance_after`, `balance_before`, `description`, `reference_number`, `transaction_date`, `transaction_type`, `account_id`) VALUES
(1, 50000.00, 1600000.00, 1550000.00, 'Deposit Balance', 'TRX202607031744310D5C8', '2026-07-03 17:44:31.000000', 'DEPOSIT', 1),
(2, 50000.00, 1650000.00, 1600000.00, 'Deposit Balance', 'TRX202607032323060A602', '2026-07-03 23:23:06.000000', 'DEPOSIT', 1),
(3, 500000.00, 500000.00, 0.00, 'Deposit Balance', 'TRX202607040005495B962', '2026-07-04 00:05:49.000000', 'DEPOSIT', 3),
(4, 50000.00, 1600000.00, 1650000.00, 'Transfer Test', 'TRX20260704000929903E0', '2026-07-04 00:09:29.000000', 'TRANSFER_OUT', 1),
(5, 50000.00, 550000.00, 500000.00, 'Transfer Test', 'TRX20260704000929903E0', '2026-07-04 00:09:29.000000', 'TRANSFER_IN', 1),
(6, 10000.00, 1590000.00, 1600000.00, 'Buat beli telur gulung', 'TRX2026070400270110E5D', '2026-07-04 00:27:01.000000', 'TRANSFER_OUT', 1),
(7, 10000.00, 560000.00, 550000.00, 'Buat beli telur gulung', 'TRX2026070400270110E5D', '2026-07-04 00:27:01.000000', 'TRANSFER_IN', 3),
(8, 50000.00, 1540000.00, 1590000.00, 'Transfer to CH100000003', 'TRX2026070416003401DC19', '2026-07-04 16:00:34.000000', 'TRANSFER_OUT', 1),
(9, 50000.00, 50000.00, 0.00, 'Transfer from CH100000001', 'TRX2026070416003401DC19', '2026-07-04 16:00:34.000000', 'TRANSFER_IN', 5);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` bigint(20) NOT NULL,
  `email` varchar(255) NOT NULL,
  `full_name` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('ADMIN','CUSTOMER') NOT NULL,
  `username` varchar(50) NOT NULL,
  `status` enum('ACTIVE','BLOCKED','INACTIVE') NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `updated_at` datetime(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `email`, `full_name`, `password`, `role`, `username`, `status`, `created_at`, `updated_at`) VALUES
(1, 'test@gmail.com', 'User Test', '$2a$10$vqm5DIUbZzPcGHAiWREbM.OYdTyrL8OY9fbNqH/oplysJ9zvhs6MC', 'CUSTOMER', 'test', 'ACTIVE', '2026-07-03 15:58:07.000000', '2026-07-03 15:58:07.000000'),
(2, 'testing@gmail.com', 'User Testing', '$2a$10$FAtW3nmFNucb.5xV2mXe7uMkSL8mS0V2pxZN0uT4v5j3Ggwl4NSWy', 'CUSTOMER', 'user', 'ACTIVE', '2026-07-04 00:05:18.000000', '2026-07-04 00:05:18.000000'),
(3, 'aysh@gmail.com', 'Aisyah', '$2a$10$cRLbDFKTthhJoG2OhvGoA..9a.80/CVbcsdUVC7hlakMGAg8.saJa', 'CUSTOMER', 'Ais', 'ACTIVE', '2026-07-04 01:53:55.000000', '2026-07-04 01:53:55.000000');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `accounts`
--
ALTER TABLE `accounts`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK6kplolsdtr3slnvx97xsy2kc8` (`account_number`),
  ADD KEY `FKnjuop33mo69pd79ctplkck40n` (`user_id`);

--
-- Indexes for table `transactions`
--
ALTER TABLE `transactions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK20w7wsg13u9srbq3bd7chfxdh` (`account_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`),
  ADD UNIQUE KEY `UKr43af9ap4edm43mmtq01oddj6` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `accounts`
--
ALTER TABLE `accounts`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `transactions`
--
ALTER TABLE `transactions`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `accounts`
--
ALTER TABLE `accounts`
  ADD CONSTRAINT `FKnjuop33mo69pd79ctplkck40n` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Constraints for table `transactions`
--
ALTER TABLE `transactions`
  ADD CONSTRAINT `FK20w7wsg13u9srbq3bd7chfxdh` FOREIGN KEY (`account_id`) REFERENCES `accounts` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
