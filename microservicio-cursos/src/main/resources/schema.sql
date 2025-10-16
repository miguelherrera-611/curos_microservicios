CREATE DATABASE IF NOT EXISTS gestion_cursos;

USE gestion_cursos;

CREATE TABLE IF NOT EXISTS cursos (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      nombre VARCHAR(200) NOT NULL,
    descripcion TEXT NOT NULL,
    instructor VARCHAR(150) NOT NULL,
    duracion_horas INT NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    cupo_maximo INT NOT NULL,
    cupo_disponible INT NOT NULL,
    fecha_inicio DATETIME NOT NULL,
    fecha_fin DATETIME NOT NULL,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nombre (nombre),
    INDEX idx_instructor (instructor),
    INDEX idx_activo (activo)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;