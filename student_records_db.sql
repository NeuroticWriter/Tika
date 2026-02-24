-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 21, 2025 at 09:52 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `student_records_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `applications`
--

CREATE TABLE `applications` (
  `id` int(11) NOT NULL,
  `student_id` int(11) DEFAULT NULL,
  `course_id` int(11) DEFAULT NULL,
  `application_date` date DEFAULT NULL,
  `status` enum('Approved','Pending','Rejected') DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `applications`
--

INSERT INTO `applications` (`id`, `student_id`, `course_id`, `application_date`, `status`) VALUES
(1, 14, 1, '2025-07-02', 'Approved'),
(2, 12, 6, '2025-07-01', 'Approved'),
(3, 17, 4, '2025-07-01', 'Approved'),
(7, 27, 6, '2025-07-03', 'Approved'),
(9, 17, 10, '2025-07-08', 'Approved'),
(12, 26, 10, '2025-07-05', 'Approved'),
(13, 25, 4, '2025-07-02', 'Approved'),
(14, 17, 6, '2025-07-06', 'Pending'),
(15, 14, 22, '2025-07-07', 'Approved'),
(16, 37, 25, '2025-07-15', 'Approved');

-- --------------------------------------------------------

--
-- Table structure for table `courses`
--

CREATE TABLE `courses` (
  `course_id` int(11) NOT NULL,
  `course_name` varchar(255) DEFAULT NULL,
  `course_code` varchar(100) DEFAULT NULL,
  `start_date` date DEFAULT NULL,
  `duration` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `courses`
--

INSERT INTO `courses` (`course_id`, `course_name`, `course_code`, `start_date`, `duration`) VALUES
(1, 'Computer Science IT', 'comSci034', '2025-07-24', '2 years'),
(4, 'Front-end Development', 'frontdev25', '2025-07-20', '1.5years'),
(6, 'Android Developer', 'anddev025', '2025-07-10', '2.5 years'),
(10, 'Data Management', 'datamg020', '2025-07-07', '2 years'),
(13, 'Angular Development', 'angdev020', '2025-07-07', '1 Year'),
(21, 'React Development', 'recdev034', '2025-07-14', '6 months'),
(22, 'Unity Developer', 'unidev030', '2025-07-09', '3 years'),
(24, 'Java EE Develop', 'javaeedev040', '2025-07-15', '2 years'),
(25, 'Data Management with Python', 'dtmpy030', '2025-07-15', '6 months');

-- --------------------------------------------------------

--
-- Table structure for table `students`
--

CREATE TABLE `students` (
  `ID` int(100) NOT NULL,
  `Name` varchar(70) NOT NULL,
  `Email` varchar(70) NOT NULL,
  `Username` varchar(70) NOT NULL,
  `Password` varchar(64) NOT NULL,
  `Address` varchar(70) NOT NULL,
  `City` varchar(70) NOT NULL,
  `State` varchar(70) NOT NULL,
  `Phone` varchar(20) NOT NULL,
  `IsAdmin` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `students`
--

INSERT INTO `students` (`ID`, `Name`, `Email`, `Username`, `Password`, `Address`, `City`, `State`, `Phone`, `IsAdmin`) VALUES
(12, 'Gopal Nepal', 'gnepal7@gmail.com', 'admin', 'admin123', 'Anamnagar', 'Kathmandu', 'Bagmati', '9841917240', 1),
(14, 'Nabindra Nepal', 'nabindra@gmail.com', 'nabindra', '20ce6ee91c428a86757700804453d4bd79c607271a86348b882d13b2d13f2614', 'Putalisadak', 'Kathmandu', 'Bagmati', '7894561230', 0),
(17, 'Yashika Nepal', 'yashika@gmail.com', 'yashika', '0c5bf2beb012283e87996e13b094f8aa45c1ee605d2c3e59ac1425f77d7364e2', 'Anamnagar', 'Kathmandu', 'Bagmati', '1234567890', 0),
(18, 'Gaumaya Thakali Serchan', 'gaumaya@gmail.com', 'gaumaya', '6b834e7bb4304239eab57ed05f25478e3d7b53bfdfb9df33697260a0014bba3a', 'Pokhara', 'Pokhara', 'Gandaki', '7894561245', 0),
(25, 'Jayaram Sapkota', 'jayaram@gmail.com', 'jayaram', 'df4defb006b66511f6b19dde82baa8a3c75931178af76a60cad25abd8f89f314', 'Ramechhap', 'Manthali', 'Bagmati', '1234567890', 0),
(26, 'Dhiraj Sapkota', 'dhiraj@gmail.com', 'dhiraj', 'a1be0dd995848eb137bff83f8418274bd841bf20e4b7320b66153d4e18f39590', 'Bhaktapur', 'Bhaktapur', 'Bagmati', '12345679845', 0),
(27, 'Nirajon Khatiwada', 'nirajan@gmail.com', 'nirajan', '966b088546f67a87279d3f69fb3e1b00a39abe2136329150b7fbbf04abe3a4ff', 'Balkhu', 'Kathmandu', 'Bagmati', '1234567890', 0),
(29, 'Den Hamal Thakuri', 'den@gmail.com', 'den', '681576f44384156007d717d27226cdccc763ebcaba136211a7cb3957796695a8', 'Udayapur', 'Gaighat', 'Koshi', '1234567890', 0),
(32, 'Jivan Dharel', 'jivan@mgil.com', 'jivan', '08ed0383a25c68798000a95c0d24c8d2ecf94477f601287148f2dff9fb7c8abb', 'Khotang', 'Diktel', 'Koshi', '1234567890', 0),
(36, 'Januka Waiba', 'januka@gmail.com', 'januka', '0b19e0b3c39d839614ca0549e6c28b9642fcedab2a3e9c656066d2936f878655', 'Baneswor', 'Kathmandu', 'Bagmati', '1234657890', 0),
(37, 'Garima Khanal', 'garima@gmail.com', 'garima', '7a10673787b8dae7ff2317512402b1710f20a6e194a67af1388ac861dfbe76ee', 'Sarlahi', 'Lanbandi', 'Madhesh', '1234567890', 0),
(38, 'Govinda Nepal', 'govinda@mail.com', 'govinda', 'fdb0ea17c66a9f835fdacaacac02c3973ea7ba9ff4e310ebcbbb64b47cf0719d', 'Chautara', 'Sindhupalchok', 'Bagmati', '1234567890', 0),
(41, 'Patrik Palerau', 'patrik@gmail.com', 'patrik', '32dea00a395cdf971e96fca99ea337aa4c47ae38aa1512ee32b355d363a54e3a', 'BisalNagar', 'Kathmandu', 'Bagmati', '1234567890', 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `applications`
--
ALTER TABLE `applications`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK_applications_course_id` (`course_id`),
  ADD KEY `FK_applications_student_id` (`student_id`);

--
-- Indexes for table `courses`
--
ALTER TABLE `courses`
  ADD PRIMARY KEY (`course_id`);

--
-- Indexes for table `students`
--
ALTER TABLE `students`
  ADD PRIMARY KEY (`ID`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `applications`
--
ALTER TABLE `applications`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT for table `courses`
--
ALTER TABLE `courses`
  MODIFY `course_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- AUTO_INCREMENT for table `students`
--
ALTER TABLE `students`
  MODIFY `ID` int(100) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=42;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `applications`
--
ALTER TABLE `applications`
  ADD CONSTRAINT `FK_applications_course_id` FOREIGN KEY (`course_id`) REFERENCES `courses` (`course_id`),
  ADD CONSTRAINT `FK_applications_student_id` FOREIGN KEY (`student_id`) REFERENCES `students` (`ID`),
  ADD CONSTRAINT `applications_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `students` (`ID`),
  ADD CONSTRAINT `applications_ibfk_2` FOREIGN KEY (`course_id`) REFERENCES `courses` (`course_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
