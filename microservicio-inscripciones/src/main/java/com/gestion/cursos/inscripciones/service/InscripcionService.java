package com.gestion.cursos.inscripciones.service;

import com.gestion.cursos.inscripciones.dto.InscripcionRequest;
import com.gestion.cursos.inscripciones.dto.InscripcionResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface InscripcionService {

    Flux<InscripcionResponse> obtenerTodas();

    Mono<InscripcionResponse> obtenerPorId(Long id);

    Mono<InscripcionResponse> crear(InscripcionRequest request);

    Mono<InscripcionResponse> actualizar(Long id, InscripcionRequest request);

    Mono<Void> eliminar(Long id);

    Mono<InscripcionResponse> confirmarInscripcion(Long id);

    Mono<InscripcionResponse> cancelarInscripcion(Long id);

    Flux<InscripcionResponse> obtenerPorCurso(Long cursoId);

    Flux<InscripcionResponse> obtenerPorEstado(String estado);

    Flux<InscripcionResponse> obtenerPorEmail(String email);
}