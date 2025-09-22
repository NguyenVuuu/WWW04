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


-- Dumping database structure for www06
CREATE DATABASE IF NOT EXISTS `www06` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_uca1400_ai_ci */;
USE `www06`;

-- Dumping structure for bảng www06.danhmuc
CREATE TABLE IF NOT EXISTS `danhmuc` (
  `MADM` int(11) NOT NULL AUTO_INCREMENT,
  `TENDANHMUC` varchar(255) NOT NULL,
  `NGUOIQUANLY` varchar(100) DEFAULT NULL,
  `GHICHU` text DEFAULT NULL,
  PRIMARY KEY (`MADM`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

-- Đang đổ dữ liệu cho bảng www06.danhmuc: ~5 rows (xấp xỉ)
INSERT INTO `danhmuc` (`MADM`, `TENDANHMUC`, `NGUOIQUANLY`, `GHICHU`) VALUES
	(1, 'Thời sự', 'Nguyễn Văn A', 'Tin tức trong nước và quốc tế'),
	(2, 'Giải trí', 'Trần Thị B', 'Tin tức về phim ảnh, âm nhạc'),
	(3, 'Thể thao', 'Lê Văn C', 'Tin tức về bóng đá, thể thao khác'),
	(4, 'Công nghệ', 'Phạm Thị D', 'Tin tức công nghệ, phần mềm, phần cứng'),
	(5, 'Giáo dục', 'Hoàng Văn E', 'Tin tức giáo dục và đào tạo');

-- Dumping structure for bảng www06.tintuc
CREATE TABLE IF NOT EXISTS `tintuc` (
  `MATT` int(11) NOT NULL AUTO_INCREMENT,
  `TIEUDE` varchar(255) NOT NULL,
  `NOIDUNGTT` varchar(255) NOT NULL,
  `LIENKET` varchar(255) NOT NULL,
  `MADM` int(11) DEFAULT NULL,
  PRIMARY KEY (`MATT`),
  KEY `MADM` (`MADM`),
  CONSTRAINT `tintuc_ibfk_1` FOREIGN KEY (`MADM`) REFERENCES `danhmuc` (`MADM`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;

-- Đang đổ dữ liệu cho bảng www06.tintuc: ~8 rows (xấp xỉ)
INSERT INTO `tintuc` (`MATT`, `TIEUDE`, `NOIDUNGTT`, `LIENKET`, `MADM`) VALUES
	(1, 'Việt Nam ký kết hiệp định thương mại mới', 'Nội dung chi tiết về hiệp định...', 'https://news.vn/trade', 1),
	(2, 'Phim bom tấn sắp ra mắt', 'Một bộ phim hành động được mong đợi...', 'https://news.vn/movie', 2),
	(3, 'Đội tuyển Việt Nam thắng đậm', 'Chi tiết trận đấu bóng đá...', 'https://news.vn/football', 3),
	(4, 'Ra mắt điện thoại mới', 'Chiếc smartphone với nhiều tính năng mới...', 'https://news.vn/tech', 4),
	(5, 'Cải cách giáo dục năm 2025', 'Những điểm mới trong chương trình học...', 'https://news.vn/edu', 5),
	(6, 'Ca sĩ nổi tiếng phát hành album mới', 'Album pop ballad được mong đợi...', 'https://news.vn/music', 2),
	(7, 'Hà Nội tổ chức giải marathon quốc tế', 'Sự kiện thể thao quy mô lớn...', 'https://news.vn/marathon', 3),
	(8, 'Ứng dụng AI hỗ trợ học tập', 'AI giúp học sinh học nhanh hơn...', 'https://news.vn/ai', 4);

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
