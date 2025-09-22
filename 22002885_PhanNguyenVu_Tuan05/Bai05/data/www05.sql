-- --------------------------------------------------------
-- Máy chủ:                      127.0.0.1
-- Phiên bản máy chủ:            11.6.2-MariaDB - mariadb.org binary distribution
-- HĐH máy chủ:                  Win64
-- HeidiSQL Phiên bản:           12.10.0.7000
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Dumping database structure for www05
CREATE DATABASE IF NOT EXISTS `www05` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_uca1400_ai_ci */;
USE `www05`;

-- Dumping structure for bảng www05.departments
CREATE TABLE IF NOT EXISTS `departments` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

-- Đang đổ dữ liệu cho bảng www05.departments: ~8 rows (xấp xỉ)
INSERT INTO `departments` (`id`, `name`) VALUES
	(1, 'Human Resources'),
	(2, 'Engineering'),
	(3, 'Marketing'),
	(4, 'Sales'),
	(5, 'Finance'),
	(6, 'FrontEnd'),
	(7, 'BackEnd'),
	(9, 'FullStack');

-- Dumping structure for bảng www05.employees
CREATE TABLE IF NOT EXISTS `employees` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `department_id` int(11) DEFAULT NULL,
  `salary` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `department_id` (`department_id`),
  CONSTRAINT `employees_ibfk_1` FOREIGN KEY (`department_id`) REFERENCES `departments` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

-- Đang đổ dữ liệu cho bảng www05.employees: ~13 rows (xấp xỉ)
INSERT INTO `employees` (`id`, `name`, `department_id`, `salary`) VALUES
	(1, 'John Doe', 6, 55000.00),
	(2, 'Jane Smith', 2, 75000.00),
	(3, 'Alice Johnson', 3, 60000.00),
	(4, 'Bob Brown', 4, 45000.00),
	(5, 'Charlie Davis', 5, 50000.00),
	(6, 'Eva Green', 2, 80000.00),
	(7, 'Mike White', 1, 58000.00),
	(8, 'Linda Black', 3, 62000.00),
	(9, 'James King', 4, 47000.00),
	(10, 'Sara Lee', 5, 52000.00),
	(11, 'Nguyenvudeptrai', 1, 500.00),
	(14, 'Mess', 2, 100.00),
	(15, 'Lenovo', 7, 200.00);

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
