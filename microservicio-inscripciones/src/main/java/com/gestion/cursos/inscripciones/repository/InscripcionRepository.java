package com.gestion.cursos.inscripciones.repository;

import com.gestion.cursos.inscripciones.model.Inscripcion;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface InscripcionRepository extends R2dbcRepository<Inscripcion, Long> {

    Flux<Inscripcion> findByCursoId(Long cursoId);

    Flux<Inscripcion> findByEstado(String estado);

    Flux<Inscripcion> findByEmailEstudiante(String email);

    Flux<Inscripcion> findByDocumentoIdentidad(String documento);

    @Query("SELECT * FROM inscripciones WHERE curso_id = :cursoId AND estado = :estado")
    Flux<Inscripcion> findByCursoIdAndEstado(Long cursoId, String estado);

    @Query("SELECT COUNT(*) FROM inscripciones WHERE curso_id = :cursoId AND estado IN ('PENDIENTE', 'CONFIRMADA')")
    Mono<Long> contarInscripcionesActivas(Long cursoId);

    @Query("SELECT * FROM inscripciones WHERE email_estudiante LIKE CONCAT('%', :email, '%')")
    Flux<Inscripcion> buscarPorEmail(String email);
}