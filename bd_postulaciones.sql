-- Evaluacion 04: Sistema de gestion de postulaciones
-- Cada microservicio tiene su propia base de datos:
--   empresa-service     -> bd_empresa
--   vacante-service     -> bd_vacante
--   postulacion-service -> bd_postulacion
-- Incluye las tablas y los datos de prueba.


CREATE DATABASE /*!32312 IF NOT EXISTS*/ `bd_empresa` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `bd_empresa`;
DROP TABLE IF EXISTS `empresa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `empresa` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `correo` varchar(255) DEFAULT NULL,
  `direccion` varchar(255) DEFAULT NULL,
  `estado` varchar(255) DEFAULT NULL,
  `razon_social` varchar(255) DEFAULT NULL,
  `ruc` varchar(255) DEFAULT NULL,
  `telefono` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
INSERT INTO `empresa` VALUES (1,'rrhh@tecsuptalento.pe','Av. Cascanueces 2221, Santa Anita','ACTIVO','Tecsup Talento SAC','20123456789','014561111');

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `bd_vacante` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `bd_vacante`;
DROP TABLE IF EXISTS `vacante`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `vacante` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `area` varchar(255) DEFAULT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  `fecha_cierre` date DEFAULT NULL,
  `id_empresa` bigint(20) DEFAULT NULL,
  `titulo` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
INSERT INTO `vacante` VALUES (1,'Tecnologia','Desarrollo de APIs REST con Spring Boot','2026-12-31',1,'Desarrollador Java Junior'),(3,'Tecnologia','Pruebas de APIs REST y documentacion','2026-12-20',1,'Analista QA');

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `bd_postulacion` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `bd_postulacion`;
DROP TABLE IF EXISTS `postulacion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `postulacion` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `correo` varchar(255) DEFAULT NULL,
  `estado` varchar(255) DEFAULT NULL,
  `fecha` date DEFAULT NULL,
  `id_vacante` bigint(20) DEFAULT NULL,
  `nombre_postulante` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
INSERT INTO `postulacion` VALUES (1,'karim@campus.test','EN_REVISION','2026-11-04',1,'Karim Sovero'),(2,'karim@campus.test','EN_REVISION','2026-12-02',3,'Karim Sovero');
