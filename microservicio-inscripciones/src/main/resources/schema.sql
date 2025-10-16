USE gestion_cursos;

CREATE TABLE IF NOT EXISTS inscripciones (
                                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             curso_id BIGINT NOT NULL,
                                             nombre_estudiante VARCHAR(200) NOT NULL,
    email_estudiante VARCHAR(150) NOT NULL,
    telefono_estudiante VARCHAR(15) NOT NULL,
    documento_identidad VARCHAR(20) NOT NULL UNIQUE,
    estado ENUM('PENDIENTE', 'CONFIRMADA', 'CANCELADA', 'COMPLETADA') DEFAULT 'PENDIENTE',
    fecha_inscripcion DATETIME NOT NULL,
    fecha_confirmacion DATETIME,
    fecha_cancelacion DATETIME,
    observaciones VARCHAR(500),
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_curso_id (curso_id),
    INDEX idx_email (email_estudiante),
    INDEX idx_estado (estado),
    INDEX idx_documento (documento_identidad)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;