package com.gestion.cursos.cursos.controller;

import com.gestion.cursos.cursos.dto.CursoRequest;
import com.gestion.cursos.cursos.dto.CursoResponse;
import com.gestion.cursos.cursos.service.CursoService;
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
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @GetMapping
    public Flux<CursoResponse> obtenerTodos() {
        log.info("GET /api/cursos - Obteniendo todos los cursos");
        return cursoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<CursoResponse>> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/cursos/{} - Obteniendo curso por ID", id);
        return cursoService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @PostMapping
    public Mono<ResponseEntity<CursoResponse>> crear(@Valid @RequestBody CursoRequest request) {
        log.info("POST /api/cursos - Creando nuevo curso");
        return cursoService.crear(request)
                .map(curso -> ResponseEntity.status(HttpStatus.CREATED).body(curso));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<CursoResponse>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody CursoRequest request) {
        log.info("PUT /api/cursos/{} - Actualizando curso", id);
        return cursoService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/cursos/{} - Eliminando curso", id);
        return cursoService.eliminar(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/activos")
    public Flux<CursoResponse> obtenerActivos() {
        log.info("GET /api/cursos/activos - Obteniendo cursos activos");
        return cursoService.obtenerActivos();
    }

    @GetMapping("/disponibles")
    public Flux<CursoResponse> obtenerDisponibles() {
        log.info("GET /api/cursos/disponibles - Obteniendo cursos disponibles");
        return cursoService.obtenerDisponibles();
    }

    @GetMapping("/buscar/instructor")
    public Flux<CursoResponse> buscarPorInstructor(@RequestParam String nombre) {
        log.info("GET /api/cursos/buscar/instructor?nombre={}", nombre);
        return cursoService.buscarPorInstructor(nombre);
    }

    @GetMapping("/buscar/nombre")
    public Flux<CursoResponse> buscarPorNombre(@RequestParam String nombre) {
        log.info("GET /api/cursos/buscar/nombre?nombre={}", nombre);
        return cursoService.buscarPorNombre(nombre);
    }
}