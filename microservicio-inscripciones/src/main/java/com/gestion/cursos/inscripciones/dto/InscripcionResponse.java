package com.gestion.cursos.inscripciones.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionResponse {

    private Long id;
    private Long cursoId;
    private String nombreCurso;
    private String nombreEstudiante;
    private String emailEstudiante;
    private String telefonoEstudiante;
    private String documentoIdentidad;
    private String estado;
    private LocalDateTime fechaInscripcion;
    private LocalDateTime fechaConfirmacion;
    private LocalDateTime fechaCancelacion;
    private String observaciones;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}