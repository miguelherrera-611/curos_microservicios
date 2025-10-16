package com.gestion.cursos.cursos.model;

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
@Table("cursos")
public class Curso {

    @Id
    private Long id;

    private String nombre;

    private String descripcion;

    private String instructor;

    private Integer duracionHoras;

    private Double precio;

    private Integer cupoMaximo;

    private Integer cupoDisponible;

    private LocalDateTime fechaInicio;

    private LocalDateTime fechaFin;

    private Boolean activo;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaActualizacion;
}