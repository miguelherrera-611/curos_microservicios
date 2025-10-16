package com.gestion.cursos.cursos.repository;

import com.gestion.cursos.cursos.model.Curso;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface CursoRepository extends R2dbcRepository<Curso, Long> {

    Flux<Curso> findByActivoTrue();

    Flux<Curso> findByInstructorContainingIgnoreCase(String instructor);

    @Query("SELECT * FROM cursos WHERE nombre LIKE CONCAT('%', :nombre, '%')")
    Flux<Curso> buscarPorNombre(String nombre);

    @Query("SELECT * FROM cursos WHERE activo = true AND cupo_disponible > 0")
    Flux<Curso> findCursosDisponibles();
}