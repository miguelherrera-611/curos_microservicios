package com.gestion.cursos.inscripciones.client;

import com.gestion.cursos.inscripciones.dto.CursoDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class CursoClient {

    private final WebClient.Builder webClientBuilder;

    @Value("${microservicio.cursos.url:http://localhost:8081}")
    private String cursosServiceUrl;

    public Mono<CursoDTO> obtenerCursoPorId(Long cursoId) {
        log.info("Consultando curso con ID: {} en {}", cursoId, cursosServiceUrl);

        return webClientBuilder.build()
                .get()
                .uri(cursosServiceUrl + "/api/cursos/{id}", cursoId)
                .retrieve()
                .bodyToMono(CursoDTO.class)
                .doOnSuccess(curso -> log.info("Curso obtenido: {}", curso.getNombre()))
                .doOnError(error -> log.error("Error al obtener curso: {}", error.getMessage()));
    }

    public Mono<Boolean> verificarDisponibilidad(Long cursoId) {
        log.info("Verificando disponibilidad del curso ID: {}", cursoId);

        return obtenerCursoPorId(cursoId)
                .map(curso -> curso.getActivo() && curso.getCupoDisponible() > 0)
                .defaultIfEmpty(false);
    }
}