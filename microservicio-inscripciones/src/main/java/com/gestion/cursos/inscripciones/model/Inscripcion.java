package com.gestion.cursos.inscripciones.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("inscripciones")
public class Inscripcion {

    @Id
    private Long id;

    private Long cursoId;

    private String nombreEstudiante;

    private String emailEstudiante;

    private String telefonoEstudiante;

    private String documentoIdentidad;

    private String estado; // PENDIENTE, CONFIRMADA, CANCELADA, COMPLETADA

    private LocalDateTime fechaInscripcion;

    private LocalDateTime fechaConfirmacion;

    private LocalDateTime fechaCancelacion;

    private String observaciones;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaActualizacion;
}