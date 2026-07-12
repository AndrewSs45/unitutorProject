-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: grupo2_unitutor
-- ------------------------------------------------------
-- Server version   8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

CREATE DATABASE IF NOT EXISTS grupo2_unitutor;
USE grupo2_unitutor;

--
-- Table structure for table `disponibilidad`
--

DROP TABLE IF EXISTS `disponibilidad`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `disponibilidad` (
                                  `id` int NOT NULL AUTO_INCREMENT,
                                  `tutor_id` int NOT NULL,
                                  `dia_semana` varchar(20) NOT NULL,
                                  `hora_inicio` time NOT NULL,
                                  `hora_fin` time NOT NULL,
                                  PRIMARY KEY (`id`),
                                  KEY `tutor_id` (`tutor_id`),
                                  CONSTRAINT `disponibilidad_ibfk_1` FOREIGN KEY (`tutor_id`) REFERENCES `tutores` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `disponibilidad`
--

LOCK TABLES `disponibilidad` WRITE;
/*!40000 ALTER TABLE `disponibilidad` DISABLE KEYS */;
INSERT INTO `disponibilidad` VALUES (1,1,'Lunes','09:00:00','11:00:00'),(2,1,'Miércoles','14:00:00','16:00:00'),(3,2,'Martes','10:00:00','12:00:00'),(4,2,'Jueves','15:00:00','17:00:00'),(5,3,'Lunes','08:00:00','10:00:00'),(6,3,'Viernes','13:00:00','15:00:00'),(7,4,'Miércoles','09:00:00','11:00:00'),(8,4,'Viernes','14:00:00','16:00:00'),(9,5,'Martes','08:00:00','10:00:00'),(10,5,'Jueves','13:00:00','15:00:00');
/*!40000 ALTER TABLE `disponibilidad` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `estudiantes`
--

DROP TABLE IF EXISTS `estudiantes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `estudiantes` (
                               `id` int NOT NULL AUTO_INCREMENT,
                               `nombre` varchar(100) NOT NULL,
                               `email` varchar(100) NOT NULL,
                               `telefono` varchar(20) DEFAULT NULL,
                               PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `estudiantes`
--

LOCK TABLES `estudiantes` WRITE;
/*!40000 ALTER TABLE `estudiantes` DISABLE KEYS */;
/*!40000 ALTER TABLE `estudiantes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `feedback`
--

DROP TABLE IF EXISTS `feedback`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `feedback` (
                            `id` int NOT NULL AUTO_INCREMENT,
                            `tutoria_id` int NOT NULL,
                            `puntaje` int DEFAULT NULL,
                            `comentario` text,
                            PRIMARY KEY (`id`),
                            KEY `tutoria_id` (`tutoria_id`),
                            CONSTRAINT `feedback_ibfk_1` FOREIGN KEY (`tutoria_id`) REFERENCES `tutorias` (`id`),
                            CONSTRAINT `feedback_chk_1` CHECK ((`puntaje` between 1 and 5))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `feedback`
--

LOCK TABLES `feedback` WRITE;
/*!40000 ALTER TABLE `feedback` DISABLE KEYS */;
/*!40000 ALTER TABLE `feedback` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `materias`
--

DROP TABLE IF EXISTS `materias`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `materias` (
                            `id` int NOT NULL AUTO_INCREMENT,
                            `nombre` varchar(100) NOT NULL,
                            `descripcion` text,
                            PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `materias`
--

LOCK TABLES `materias` WRITE;
/*!40000 ALTER TABLE `materias` DISABLE KEYS */;
INSERT INTO `materias` VALUES (1,'Matemáticas','Tutorías de matemáticas básicas y avanzadas'),(2,'Programación','Tutorías de Java y estructuras de datos'),(3,'Física','Tutorías de física general y mecánica'),(4,'Química','Tutorías de química general y orgánica'),(5,'Historia','Tutorías de historia universal');
/*!40000 ALTER TABLE `materias` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tutores`
--

DROP TABLE IF EXISTS `tutores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tutores` (
                           `id` int NOT NULL AUTO_INCREMENT,
                           `nombre` varchar(100) NOT NULL,
                           `email` varchar(100) NOT NULL,
                           `telefono` varchar(20) DEFAULT NULL,
                           `materia_id` int DEFAULT NULL,
                           PRIMARY KEY (`id`),
                           KEY `materia_id` (`materia_id`),
                           CONSTRAINT `tutores_ibfk_1` FOREIGN KEY (`materia_id`) REFERENCES `materias` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tutores`
--

LOCK TABLES `tutores` WRITE;
/*!40000 ALTER TABLE `tutores` DISABLE KEYS */;
INSERT INTO `tutores` VALUES (1,'Ana López','ana@email.com','123456',1),(2,'Juan Pérez','juan@email.com','234567',2),(3,'Laura García','laura@email.com','345678',3),(4,'Carlos Ruiz','carlos@email.com','456789',4),(5,'Sofía Martínez','sofia@email.com','567890',5);
/*!40000 ALTER TABLE `tutores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tutorias`
--

DROP TABLE IF EXISTS `tutorias`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tutorias` (
                            `id` int NOT NULL AUTO_INCREMENT,
                            `estudiante_id` int NOT NULL,
                            `tutor_id` int NOT NULL,
                            `materia_id` int NOT NULL,
                            `fecha` date NOT NULL,
                            `hora` time NOT NULL,
                            `estado` enum('agendada','concluida','cancelada') DEFAULT 'agendada',
                            PRIMARY KEY (`id`),
                            KEY `estudiante_id` (`estudiante_id`),
                            KEY `tutor_id` (`tutor_id`),
                            KEY `materia_id` (`materia_id`),
                            CONSTRAINT `tutorias_ibfk_1` FOREIGN KEY (`estudiante_id`) REFERENCES `estudiantes` (`id`),
                            CONSTRAINT `tutorias_ibfk_2` FOREIGN KEY (`tutor_id`) REFERENCES `tutores` (`id`),
                            CONSTRAINT `tutorias_ibfk_3` FOREIGN KEY (`materia_id`) REFERENCES `materias` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tutorias`
--

LOCK TABLES `tutorias` WRITE;
/*!40000 ALTER TABLE `tutorias` DISABLE KEYS */;
/*!40000 ALTER TABLE `tutorias` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

-- Creación de usuario y privilegios
CREATE USER 'UniTutorAdmin'@'%' IDENTIFIED BY 'UniTutor4dm1n2025';
GRANT ALL PRIVILEGES ON grupo2_unitutor.* TO 'UniTutorAdmin'@'%';
FLUSH PRIVILEGES;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-21  6:57:59