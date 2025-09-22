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


-- Dumping database structure for employee_jpa
CREATE DATABASE IF NOT EXISTS `employee_jpa` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_uca1400_ai_ci */;
USE `employee_jpa`;

-- Dumping structure for bảng employee_jpa.departments
CREATE TABLE IF NOT EXISTS `departments` (
  `dept_id` int(11) NOT NULL,
  `dept_name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`dept_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

-- Đang đổ dữ liệu cho bảng employee_jpa.departments: ~5 rows (xấp xỉ)
INSERT INTO `departments` (`dept_id`, `dept_name`) VALUES
	(1, 'FE'),
	(2, 'BE'),
	(3, 'FS'),
	(4, 'TE'),
	(5, 'MK');

-- Dumping structure for bảng employee_jpa.employees
CREATE TABLE IF NOT EXISTS `employees` (
  `emp_id` int(11) NOT NULL AUTO_INCREMENT,
  `salary` double NOT NULL,
  `emp_name` varchar(255) NOT NULL,
  `role` varchar(255) NOT NULL,
  `dept_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`emp_id`),
  KEY `FK8fcq4opjusnahh25dvhjr0v78` (`dept_id`),
  CONSTRAINT `FK8fcq4opjusnahh25dvhjr0v78` FOREIGN KEY (`dept_id`) REFERENCES `departments` (`dept_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

-- Đang đổ dữ liệu cho bảng employee_jpa.employees: ~2 rows (xấp xỉ)
INSERT INTO `employees` (`emp_id`, `salary`, `emp_name`, `role`, `dept_id`) VALUES
	(1, 100, 'Harry', 'dev', 1),
	(2, 200, 'Ron', 'lead', 1),
	(3, 8000, 'Alice', 'Developer', 1),
	(4, 8000, 'Steve', 'Tester', 4),
	(5, 8000, 'Steve', 'Tester', 4);

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
