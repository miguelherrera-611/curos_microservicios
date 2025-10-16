package com.gestion.cursos.inscripciones.controller;

import com.gestion.cursos.inscripciones.dto.InscripcionRequest;
import com.gestion.cursos.inscripciones.dto.InscripcionResponse;
import com.gestion.cursos.inscripciones.service.InscripcionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/api/inscripciones")
@RequiredArgsConstructor
public class InscripcionController {

    private final InscripcionService inscripcionService;

    @GetMapping
    public Flux<InscripcionResponse> obtenerTodas() {
        log.info("GET /api/inscripciones - Obteniendo todas las inscripciones");
        return inscripcionService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<InscripcionResponse>> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/inscripciones/{} - Obteniendo inscripción por ID", id);
        return inscripcionService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @PostMapping
    public Mono<ResponseEntity<InscripcionResponse>> crear(@Valid @RequestBody InscripcionRequest request) {
        log.info("POST /api/inscripciones - Creando nueva inscripción");
        return inscripcionService.crear(request)
                .map(inscripcion -> ResponseEntity.status(HttpStatus.CREATED).body(inscripcion));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<InscripcionResponse>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody InscripcionRequest request) {
        log.info("PUT /api/inscripciones/{} - Actualizando inscripción", id);
        return inscripcionService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/inscripciones/{} - Eliminando inscripción", id);
        return inscripcionService.eliminar(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @PatchMapping("/{id}/confirmar")
    public Mono<ResponseEntity<InscripcionResponse>> confirmar(@PathVariable Long id) {
        log.info("PATCH /api/inscripciones/{}/confirmar - Confirmando inscripción", id);
        return inscripcionService.confirmarInscripcion(id)
                .map(ResponseEntity::ok);
    }

    @PatchMapping("/{id}/cancelar")
    public Mono<ResponseEntity<InscripcionResponse>> cancelar(@PathVariable Long id) {
        log.info("PATCH /api/inscripciones/{}/cancelar - Cancelando inscripción", id);
        return inscripcionService.cancelarInscripcion(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/curso/{cursoId}")
    public Flux<InscripcionResponse> obtenerPorCurso(@PathVariable Long cursoId) {
        log.info("GET /api/inscripciones/curso/{} - Obteniendo inscripciones por curso", cursoId);
        return inscripcionService.obtenerPorCurso(cursoId);
    }

    @GetMapping("/estado/{estado}")
    public Flux<InscripcionResponse> obtenerPorEstado(@PathVariable String estado) {
        log.info("GET /api/inscripciones/estado/{} - Obteniendo inscripciones por estado", estado);
        return inscripcionService.obtenerPorEstado(estado);
    }

    @GetMapping("/buscar/email")
    public Flux<InscripcionResponse> buscarPorEmail(@RequestParam String email) {
        log.info("GET /api/inscripciones/buscar/email?email={}", email);
        return inscripcionService.obtenerPorEmail(email);
    }
}