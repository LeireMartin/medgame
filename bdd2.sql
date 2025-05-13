-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: proyecto
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `notas`
--

DROP TABLE IF EXISTS `notas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notas` (
  `id_usuario` int NOT NULL,
  `id_videojuego` int NOT NULL,
  `nota` decimal(3,1) DEFAULT NULL,
  `titulo_res` varchar(100) DEFAULT NULL,
  `coment_res` text,
  `fecha_res` date NOT NULL DEFAULT (curdate()),
  PRIMARY KEY (`id_usuario`,`id_videojuego`),
  KEY `id_videojuego` (`id_videojuego`),
  CONSTRAINT `notas_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id`) ON DELETE CASCADE,
  CONSTRAINT `notas_ibfk_2` FOREIGN KEY (`id_videojuego`) REFERENCES `videojuegos` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notas`
--

LOCK TABLES `notas` WRITE;
/*!40000 ALTER TABLE `notas` DISABLE KEYS */;
INSERT INTO `notas` VALUES (1,2,10.0,NULL,NULL,'2025-05-12'),(1,3,10.0,NULL,NULL,'2025-05-12'),(1,4,9.5,NULL,NULL,'2025-05-12'),(1,5,8.0,NULL,NULL,'2025-05-12'),(1,6,9.0,NULL,NULL,'2025-05-12'),(1,7,8.5,NULL,NULL,'2025-05-12'),(1,8,9.0,NULL,NULL,'2025-05-12'),(1,9,8.2,NULL,NULL,'2025-05-12'),(1,10,7.5,NULL,NULL,'2025-05-12'),(1,11,9.0,NULL,NULL,'2025-05-12'),(1,12,8.8,NULL,NULL,'2025-05-12'),(1,13,8.0,NULL,NULL,'2025-05-12'),(1,14,9.0,NULL,NULL,'2025-05-12'),(1,15,8.3,NULL,NULL,'2025-05-12'),(1,16,8.0,NULL,NULL,'2025-05-12'),(1,17,8.9,NULL,NULL,'2025-05-12'),(1,18,8.2,NULL,NULL,'2025-05-12'),(1,19,8.0,NULL,NULL,'2025-05-12'),(1,20,9.5,NULL,NULL,'2025-05-12'),(2,2,9.1,NULL,NULL,'2025-05-12'),(2,3,9.4,NULL,NULL,'2025-05-12'),(2,4,8.8,NULL,NULL,'2025-05-12'),(2,5,9.2,NULL,NULL,'2025-05-12'),(2,6,9.0,NULL,NULL,'2025-05-12'),(2,7,8.7,NULL,NULL,'2025-05-12'),(2,8,8.9,NULL,NULL,'2025-05-12'),(2,9,8.5,NULL,NULL,'2025-05-12'),(2,10,9.1,NULL,NULL,'2025-05-12'),(2,11,9.0,NULL,NULL,'2025-05-12'),(3,2,9.3,NULL,NULL,'2025-05-12'),(3,3,9.0,NULL,NULL,'2025-05-12'),(3,4,8.9,NULL,NULL,'2025-05-12'),(3,5,8.6,NULL,NULL,'2025-05-12'),(3,6,9.4,NULL,NULL,'2025-05-12'),(3,7,9.2,NULL,NULL,'2025-05-12'),(3,8,8.8,NULL,NULL,'2025-05-12'),(3,9,9.0,NULL,NULL,'2025-05-12'),(3,12,8.5,NULL,NULL,'2025-05-12'),(4,2,6.5,NULL,NULL,'2025-05-12'),(4,3,5.0,NULL,NULL,'2025-05-12'),(4,5,7.0,NULL,NULL,'2025-05-12'),(4,7,9.0,NULL,NULL,'2025-05-12'),(4,12,9.0,NULL,NULL,'2025-05-12'),(4,13,8.0,NULL,NULL,'2025-05-12'),(4,15,10.0,NULL,NULL,'2025-05-12'),(4,16,10.0,NULL,NULL,'2025-05-12'),(4,17,10.0,NULL,NULL,'2025-05-12'),(4,18,5.0,NULL,NULL,'2025-05-12'),(4,20,10.0,NULL,NULL,'2025-05-12'),(5,2,9.0,NULL,NULL,'2025-05-12'),(5,3,9.0,NULL,NULL,'2025-05-12'),(5,4,9.0,NULL,NULL,'2025-05-12'),(5,5,5.0,NULL,NULL,'2025-05-12'),(5,6,7.5,NULL,NULL,'2025-05-12'),(5,7,9.0,NULL,NULL,'2025-05-12'),(5,8,10.0,NULL,NULL,'2025-05-12'),(5,9,6.5,NULL,NULL,'2025-05-12'),(5,11,7.0,NULL,NULL,'2025-05-12'),(5,12,8.0,NULL,NULL,'2025-05-12'),(5,14,8.0,NULL,NULL,'2025-05-12'),(5,15,7.0,NULL,NULL,'2025-05-12'),(5,16,7.5,NULL,NULL,'2025-05-12'),(5,17,8.0,NULL,NULL,'2025-05-12'),(5,18,8.0,NULL,NULL,'2025-05-12'),(5,19,5.0,NULL,NULL,'2025-05-12'),(5,20,7.5,NULL,NULL,'2025-05-12'),(6,2,8.6,NULL,NULL,'2025-05-12'),(6,3,9.1,NULL,NULL,'2025-05-12'),(6,4,9.2,NULL,NULL,'2025-05-12'),(6,5,9.0,NULL,NULL,'2025-05-12'),(6,6,9.4,NULL,NULL,'2025-05-12'),(6,7,9.1,NULL,NULL,'2025-05-12'),(6,8,8.9,NULL,NULL,'2025-05-12'),(6,9,9.0,NULL,NULL,'2025-05-12'),(6,15,8.6,NULL,NULL,'2025-05-12'),(7,3,9.3,NULL,NULL,'2025-05-12'),(7,5,9.1,NULL,NULL,'2025-05-12'),(7,6,8.8,NULL,NULL,'2025-05-12'),(7,8,8.9,NULL,NULL,'2025-05-12'),(7,10,9.2,NULL,NULL,'2025-05-12'),(7,12,8.6,NULL,NULL,'2025-05-12'),(7,14,8.9,NULL,NULL,'2025-05-12'),(7,16,9.0,NULL,NULL,'2025-05-12'),(7,17,8.5,NULL,NULL,'2025-05-12'),(8,2,9.0,NULL,NULL,'2025-05-12'),(8,4,9.1,NULL,NULL,'2025-05-12'),(8,6,9.4,NULL,NULL,'2025-05-12'),(8,7,9.3,NULL,NULL,'2025-05-12'),(8,8,9.2,NULL,NULL,'2025-05-12'),(8,9,8.8,NULL,NULL,'2025-05-12'),(8,11,8.9,NULL,NULL,'2025-05-12'),(8,13,9.0,NULL,NULL,'2025-05-12'),(8,14,8.5,NULL,NULL,'2025-05-12'),(8,15,9.1,NULL,NULL,'2025-05-12'),(9,3,8.9,NULL,NULL,'2025-05-12'),(9,5,8.6,NULL,NULL,'2025-05-12'),(9,7,8.5,NULL,NULL,'2025-05-12'),(9,9,8.3,NULL,NULL,'2025-05-12'),(9,10,9.0,NULL,NULL,'2025-05-12'),(9,12,9.1,NULL,NULL,'2025-05-12'),(9,13,8.8,NULL,NULL,'2025-05-12'),(9,14,8.7,NULL,NULL,'2025-05-12'),(9,16,9.2,NULL,NULL,'2025-05-12'),(10,2,9.3,NULL,NULL,'2025-05-12'),(10,4,9.0,NULL,NULL,'2025-05-12'),(10,6,8.9,NULL,NULL,'2025-05-12'),(10,8,8.7,NULL,NULL,'2025-05-12'),(10,10,9.2,NULL,NULL,'2025-05-12'),(10,11,8.8,NULL,NULL,'2025-05-12'),(10,13,8.6,NULL,NULL,'2025-05-12'),(10,15,8.9,NULL,NULL,'2025-05-12'),(10,16,8.5,NULL,NULL,'2025-05-12'),(10,17,9.0,NULL,NULL,'2025-05-12'),(11,3,9.2,NULL,NULL,'2025-05-12'),(11,5,8.9,NULL,NULL,'2025-05-12'),(11,7,8.8,NULL,NULL,'2025-05-12'),(11,9,9.0,NULL,NULL,'2025-05-12'),(11,11,9.3,NULL,NULL,'2025-05-12'),(11,12,9.1,NULL,NULL,'2025-05-12'),(11,14,8.7,NULL,NULL,'2025-05-12'),(11,15,9.0,NULL,NULL,'2025-05-12'),(11,18,8.9,NULL,NULL,'2025-05-12'),(12,2,9.3,NULL,NULL,'2025-05-12'),(12,4,9.2,NULL,NULL,'2025-05-12'),(12,6,9.1,NULL,NULL,'2025-05-12'),(12,8,9.0,NULL,NULL,'2025-05-12'),(12,10,8.9,NULL,NULL,'2025-05-12'),(12,12,8.8,NULL,NULL,'2025-05-12'),(12,14,8.6,NULL,NULL,'2025-05-12'),(12,16,9.0,NULL,NULL,'2025-05-12'),(12,17,9.1,NULL,NULL,'2025-05-12'),(12,19,9.0,NULL,NULL,'2025-05-12'),(13,3,9.5,NULL,NULL,'2025-05-12'),(13,5,9.3,NULL,NULL,'2025-05-12'),(13,7,9.0,NULL,NULL,'2025-05-12'),(13,9,9.2,NULL,NULL,'2025-05-12'),(13,11,8.7,NULL,NULL,'2025-05-12'),(13,13,9.1,NULL,NULL,'2025-05-12'),(13,15,8.9,NULL,NULL,'2025-05-12'),(13,16,9.0,NULL,NULL,'2025-05-12'),(13,18,9.2,NULL,NULL,'2025-05-12'),(13,20,9.4,NULL,NULL,'2025-05-12'),(14,2,9.3,NULL,NULL,'2025-05-12'),(14,4,9.2,NULL,NULL,'2025-05-12'),(14,6,9.0,NULL,NULL,'2025-05-12'),(14,8,9.1,NULL,NULL,'2025-05-12'),(14,10,9.2,NULL,NULL,'2025-05-12'),(14,12,8.8,NULL,NULL,'2025-05-12'),(14,14,9.0,NULL,NULL,'2025-05-12'),(14,16,8.9,NULL,NULL,'2025-05-12'),(14,18,9.3,NULL,NULL,'2025-05-12'),(15,2,9.1,NULL,NULL,'2025-05-12'),(15,3,9.0,NULL,NULL,'2025-05-12'),(15,4,8.9,NULL,NULL,'2025-05-12'),(15,5,8.8,NULL,NULL,'2025-05-12'),(15,6,8.7,NULL,NULL,'2025-05-12'),(15,7,8.6,NULL,NULL,'2025-05-12'),(15,8,8.5,NULL,NULL,'2025-05-12'),(15,9,8.4,NULL,NULL,'2025-05-12'),(15,10,8.3,NULL,NULL,'2025-05-12'),(16,11,9.4,NULL,NULL,'2025-05-12'),(16,12,9.3,NULL,NULL,'2025-05-12'),(16,13,9.2,NULL,NULL,'2025-05-12'),(16,14,9.1,NULL,NULL,'2025-05-12'),(16,15,9.0,NULL,NULL,'2025-05-12'),(16,16,8.9,NULL,NULL,'2025-05-12'),(16,17,8.8,NULL,NULL,'2025-05-12'),(16,18,8.7,NULL,NULL,'2025-05-12'),(16,19,8.6,NULL,NULL,'2025-05-12'),(16,20,8.5,NULL,NULL,'2025-05-12'),(17,3,9.4,NULL,NULL,'2025-05-12'),(17,5,9.5,NULL,NULL,'2025-05-12'),(17,7,9.0,NULL,NULL,'2025-05-12'),(17,9,8.9,NULL,NULL,'2025-05-12'),(17,11,9.2,NULL,NULL,'2025-05-12'),(17,13,9.1,NULL,NULL,'2025-05-12'),(17,15,8.8,NULL,NULL,'2025-05-12'),(17,17,8.7,NULL,NULL,'2025-05-12'),(17,19,8.6,NULL,NULL,'2025-05-12'),(18,2,9.1,NULL,NULL,'2025-05-12'),(18,4,9.2,NULL,NULL,'2025-05-12'),(18,6,9.3,NULL,NULL,'2025-05-12'),(18,8,9.4,NULL,NULL,'2025-05-12'),(18,10,9.2,NULL,NULL,'2025-05-12'),(18,12,9.0,NULL,NULL,'2025-05-12'),(18,14,8.9,NULL,NULL,'2025-05-12'),(18,16,9.1,NULL,NULL,'2025-05-12'),(18,18,8.8,NULL,NULL,'2025-05-12'),(18,20,8.7,NULL,NULL,'2025-05-12'),(19,3,9.4,NULL,NULL,'2025-05-12'),(19,5,9.3,NULL,NULL,'2025-05-12'),(19,7,9.2,NULL,NULL,'2025-05-12'),(19,9,9.1,NULL,NULL,'2025-05-12'),(19,11,9.0,NULL,NULL,'2025-05-12'),(19,13,8.9,NULL,NULL,'2025-05-12'),(19,15,8.8,NULL,NULL,'2025-05-12'),(19,17,8.7,NULL,NULL,'2025-05-12'),(19,19,8.6,NULL,NULL,'2025-05-12'),(20,2,9.0,NULL,NULL,'2025-05-12'),(20,4,9.1,NULL,NULL,'2025-05-12'),(20,6,9.2,NULL,NULL,'2025-05-12'),(20,8,9.3,NULL,NULL,'2025-05-12'),(20,10,9.2,NULL,NULL,'2025-05-12'),(20,12,9.1,NULL,NULL,'2025-05-12'),(20,14,9.0,NULL,NULL,'2025-05-12'),(20,16,8.9,NULL,NULL,'2025-05-12'),(20,18,8.8,NULL,NULL,'2025-05-12'),(20,20,8.7,NULL,NULL,'2025-05-12');
/*!40000 ALTER TABLE `notas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(50) DEFAULT NULL,
  `apellidos` varchar(100) DEFAULT NULL,
  `dni` varchar(15) DEFAULT NULL,
  `gmail` varchar(100) DEFAULT NULL,
  `telefono` varchar(15) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `dni` (`dni`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES (1,'Daniel','Vega Alcázar','32098557X','danielva@gmail.com','612345678'),(2,'Leire','Martin Lusarreta','18024596X','leireml@gmail.com','622345679'),(3,'Alberto','Vega Alcazar','75934061D','albertova@gmail.com','632345680'),(4,'Maria de la Paz','Romero de Jesus','90328547Z','marypazrdj@gmail.com','642345681'),(5,'Alberto','Ortega Garcia','54837210B','albertoog@gmail.com','652345682'),(6,'Cristian','Lopez Gonzalez','37489625L','cristianlg@gmail.com','662345683'),(7,'Vicente','Garcia Sanchez','21758394P','vicentegs@gmail.com','672345684'),(8,'Alejandro','Parrado Alvarez','89647013W','alejandropa@gmail.com','682345685'),(9,'Daniel','Pinteño Guerra','13085642N','danielpg@gmail.com','692345686'),(10,'Eduardo','Labarta Rosado','36279048G','eduardolr@gmail.com','602345687'),(11,'Diego','Cancela Caro','48572109K','diegocc@gmail.com','612345688'),(12,'Francisco','Heredia Perez','60298374Y','franciscohp@gmail.com','622345689'),(13,'Ivan','Infantes Muñoz','71830642E','ivanim@gmail.com','632345690'),(14,'Ignacio','Rivas Cardenas','23597480H','ignaciorc@gmail.com','642345691'),(15,'Ana Cristina','Solis Jimenez','39480576J','anacsj@gmail.com','652345692'),(16,'Enrique','Garcia Arjona','54367892R','Enriquega@gmail.com','662345693'),(17,'Jesus','Alcocer Rodriguez','67028415S','jesusar@gmail.com','672345694'),(18,'Cristian','Gracia Acosta','82549160C','cristianga@gmail.com','682345695'),(19,'Jesus','Alcocer Fernandez','10293847T','jesusaf@gmail.com','692345696'),(20,'Jose Maria','Villalba Gerena','92837465Q','josemariavg@gmail.com','602345697');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `videojuegos`
--

DROP TABLE IF EXISTS `videojuegos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `videojuegos` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) DEFAULT NULL,
  `genero` varchar(50) DEFAULT NULL,
  `año_lanzamiento` int DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `videojuegos`
--

LOCK TABLES `videojuegos` WRITE;
/*!40000 ALTER TABLE `videojuegos` DISABLE KEYS */;
INSERT INTO `videojuegos` VALUES (1,'Half-Life','Shooter',1998),(2,'Portal 2','Puzzle',2011),(3,'Shadow Of The Colossus','Aventura',2005),(4,'Skyrim','Accion',2011),(5,'Fortnite','Battle Royale',2017),(6,'Counter-Strike','Shooter',1999),(7,'Super Mario Bros 3','Plataforma',1988),(8,'The Legend of Zelda: Ocarina of Time','Plataforma',1998),(9,'Sonic the Hedgehog','Plataforma',1991),(10,'The Forest','Survival Horror',2014),(11,'Doom','Shooter',1993),(12,'Grand Theft Auto V','Mundo abierto',2013),(13,'Valorant','Shooter',2020),(14,'Assetto Corsa','Carreras',2013),(15,'Wii Sports','Deportes',2006),(16,'Animal Crossing: New Leaf','Aventura',2012),(17,'Mario Kart Wii','Carreras',2008),(18,'Fifa 17','Deportes',2016),(19,'Age of Empires III','Estrategia',2005),(20,'Minecraft','Aventura',2009);
/*!40000 ALTER TABLE `videojuegos` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-12 14:03:56
