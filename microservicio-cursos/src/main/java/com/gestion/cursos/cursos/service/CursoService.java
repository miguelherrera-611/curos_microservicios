package com.gestion.cursos.cursos.service;

import com.gestion.cursos.cursos.dto.CursoRequest;
import com.gestion.cursos.cursos.dto.CursoResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CursoService {

    Flux<CursoResponse> obtenerTodos();

    Mono<CursoResponse> obtenerPorId(Long id);

    Mono<CursoResponse> crear(CursoRequest request);

    Mono<CursoResponse> actualizar(Long id, CursoRequest request);

    Mono<Void> eliminar(Long id);

    Flux<CursoResponse> obtenerActivos();

    Flux<CursoResponse> obtenerDisponibles();

    Flux<CursoResponse> buscarPorInstructor(String instructor);

    Flux<CursoResponse> buscarPorNombre(String nombre);
}