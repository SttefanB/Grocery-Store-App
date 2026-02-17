CREATE DATABASE  IF NOT EXISTS `magazinalimentar` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `magazinalimentar`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: magazinalimentar
-- ------------------------------------------------------
-- Server version	8.0.44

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

--
-- Table structure for table `achizitii`
--

DROP TABLE IF EXISTS `achizitii`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `achizitii` (
  `achizitieid` bigint unsigned NOT NULL AUTO_INCREMENT,
  `clientid` bigint unsigned DEFAULT NULL,
  `produsid` bigint unsigned DEFAULT NULL,
  `data_achizitie` date DEFAULT NULL,
  `cantitate` int DEFAULT NULL,
  PRIMARY KEY (`achizitieid`),
  KEY `fk1` (`clientid`),
  KEY `fk2` (`produsid`),
  CONSTRAINT `fk1` FOREIGN KEY (`clientid`) REFERENCES `clienti` (`clientid`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk2` FOREIGN KEY (`produsid`) REFERENCES `produsalimentar` (`produsid`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `achizitii`
--

LOCK TABLES `achizitii` WRITE;
/*!40000 ALTER TABLE `achizitii` DISABLE KEYS */;
INSERT INTO `achizitii` VALUES (24,54,10,'2026-01-08',2),(25,59,12,'2026-01-01',15),(26,55,10,'2026-01-15',15),(27,59,10,'2026-01-02',13);
/*!40000 ALTER TABLE `achizitii` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `clienti`
--

DROP TABLE IF EXISTS `clienti`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clienti` (
  `clientid` bigint unsigned NOT NULL AUTO_INCREMENT,
  `nume` varchar(45) DEFAULT NULL,
  `prenume` varchar(45) DEFAULT NULL,
  `adresa` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`clientid`)
) ENGINE=InnoDB AUTO_INCREMENT=63 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `clienti`
--

LOCK TABLES `clienti` WRITE;
/*!40000 ALTER TABLE `clienti` DISABLE KEYS */;
INSERT INTO `clienti` VALUES (54,'Bosie','Stefan','Galati'),(55,'Andrei','Alexandru',' Bucuresti'),(59,'Cristi','Chirac','Regie'),(62,'Petrea','Cristian','Fundeni');
/*!40000 ALTER TABLE `clienti` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `furnizare`
--

DROP TABLE IF EXISTS `furnizare`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `furnizare` (
  `furnizareid` bigint unsigned NOT NULL AUTO_INCREMENT,
  `producatorid` bigint unsigned DEFAULT NULL,
  `produsid` bigint unsigned DEFAULT NULL,
  `pret` float DEFAULT NULL,
  `data_livrare` date DEFAULT NULL,
  PRIMARY KEY (`furnizareid`),
  KEY `fk3` (`produsid`),
  KEY `fk4` (`producatorid`),
  CONSTRAINT `fk3` FOREIGN KEY (`produsid`) REFERENCES `produsalimentar` (`produsid`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk4` FOREIGN KEY (`producatorid`) REFERENCES `producatori` (`producatorid`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `furnizare`
--

LOCK TABLES `furnizare` WRITE;
/*!40000 ALTER TABLE `furnizare` DISABLE KEYS */;
INSERT INTO `furnizare` VALUES (11,22,10,13.5,'2025-12-31'),(12,22,12,23.5,'2026-01-01');
/*!40000 ALTER TABLE `furnizare` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producatori`
--

DROP TABLE IF EXISTS `producatori`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producatori` (
  `producatorid` bigint unsigned NOT NULL AUTO_INCREMENT,
  `denumire` varchar(45) DEFAULT NULL,
  `tara_origine` varchar(45) DEFAULT NULL,
  `adresa` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`producatorid`)
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producatori`
--

LOCK TABLES `producatori` WRITE;
/*!40000 ALTER TABLE `producatori` DISABLE KEYS */;
INSERT INTO `producatori` VALUES (22,'Barilla','Italia','Bologna'),(26,'zdfdf','dfdfd','fdfdf');
/*!40000 ALTER TABLE `producatori` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `produsalimentar`
--

DROP TABLE IF EXISTS `produsalimentar`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `produsalimentar` (
  `produsid` bigint unsigned NOT NULL AUTO_INCREMENT,
  `denumire` varchar(45) DEFAULT NULL,
  `data_producere` date DEFAULT NULL,
  `data_expirare` date DEFAULT NULL,
  PRIMARY KEY (`produsid`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `produsalimentar`
--

LOCK TABLES `produsalimentar` WRITE;
/*!40000 ALTER TABLE `produsalimentar` DISABLE KEYS */;
INSERT INTO `produsalimentar` VALUES (10,'Cozonac','2025-12-05','2026-01-02'),(11,'Toba','2025-12-19','2026-01-03'),(12,'Lasagna','2025-12-19','2026-01-09'),(14,'Ginul','2026-01-09','2026-01-29'),(16,'Cozonac','2026-01-09','2026-01-22');
/*!40000 ALTER TABLE `produsalimentar` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `utilizatori`
--

DROP TABLE IF EXISTS `utilizatori`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `utilizatori` (
  `userid` bigint unsigned NOT NULL AUTO_INCREMENT,
  `email` varchar(100) DEFAULT NULL,
  `parola` varchar(255) DEFAULT NULL,
  `rol` enum('admin','client') DEFAULT 'client',
  PRIMARY KEY (`userid`),
  UNIQUE KEY `email` (`email`),
  UNIQUE KEY `email_2` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `utilizatori`
--

LOCK TABLES `utilizatori` WRITE;
/*!40000 ALTER TABLE `utilizatori` DISABLE KEYS */;
INSERT INTO `utilizatori` VALUES (1,'admin@gmail.ro','240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9','admin'),(2,'client@gmail.ro','186474c1f2c2f735a54c2cf82ee8e87f2a5cd30940e280029363fecedfc5328c','client'),(4,'cristi@gmail.ro','e2ed3b809e2661a47d1c7ea034bf3374310fab2ec7f86f6d33bde527ccf7f738','client'),(5,'stefan@gmail.ro','1289eaef66f47fa37c547e2049a8389a3f7d3648d95b1e1c921921407fc11f50','client'),(6,'cristi@gmail.com','e2ed3b809e2661a47d1c7ea034bf3374310fab2ec7f86f6d33bde527ccf7f738','client');
/*!40000 ALTER TABLE `utilizatori` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-01-12 19:04:53
