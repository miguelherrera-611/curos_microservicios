package com.gestion.cursos.inscripciones.service.impl;

import com.gestion.cursos.inscripciones.client.CursoClient;
import com.gestion.cursos.inscripciones.dto.InscripcionRequest;
import com.gestion.cursos.inscripciones.dto.InscripcionResponse;
import com.gestion.cursos.inscripciones.exception.CursoNoDisponibleException;
import com.gestion.cursos.inscripciones.exception.InscripcionNotFoundException;
import com.gestion.cursos.inscripciones.model.Inscripcion;
import com.gestion.cursos.inscripciones.repository.InscripcionRepository;
import com.gestion.cursos.inscripciones.service.InscripcionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class InscripcionServiceImpl implements InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final CursoClient cursoClient;

    @Override
    public Flux<InscripcionResponse> obtenerTodas() {
        log.info("Obteniendo todas las inscripciones");
        return inscripcionRepository.findAll()
                .flatMap(this::mapToResponse)
                .doOnComplete(() -> log.info("Inscripciones obtenidas exitosamente"));
    }

    @Override
    public Mono<InscripcionResponse> obtenerPorId(Long id) {
        log.info("Buscando inscripción con ID: {}", id);
        return inscripcionRepository.findById(id)
                .flatMap(this::mapToResponse)
                .switchIfEmpty(Mono.error(new InscripcionNotFoundException("Inscripción no encontrada con ID: " + id)))
                .doOnSuccess(inscripcion -> log.info("Inscripción encontrada: {}", inscripcion.getId()));
    }

    @Override
    public Mono<InscripcionResponse> crear(InscripcionRequest request) {
        log.info("Creando nueva inscripción para curso ID: {}", request.getCursoId());

        return cursoClient.verificarDisponibilidad(request.getCursoId())
                .flatMap(disponible -> {
                    if (!disponible) {
                        return Mono.error(new CursoNoDisponibleException(
                                "El curso no está disponible o no tiene cupos disponibles"));
                    }

                    Inscripcion inscripcion = Inscripcion.builder()
                            .cursoId(request.getCursoId())
                            .nombreEstudiante(request.getNombreEstudiante())
                            .emailEstudiante(request.getEmailEstudiante())
                            .telefonoEstudiante(request.getTelefonoEstudiante())
                            .documentoIdentidad(request.getDocumentoIdentidad())
                            .estado("PENDIENTE")
                            .fechaInscripcion(LocalDateTime.now())
                            .observaciones(request.getObservaciones())
                            .fechaCreacion(LocalDateTime.now())
                            .fechaActualizacion(LocalDateTime.now())
                            .build();

                    return inscripcionRepository.save(inscripcion);
                })
                .flatMap(this::mapToResponse)
                .doOnSuccess(inscripcion -> log.info("Inscripción creada exitosamente con ID: {}", inscripcion.getId()));
    }

    @Override
    public Mono<InscripcionResponse> actualizar(Long id, InscripcionRequest request) {
        log.info("Actualizando inscripción con ID: {}", id);

        return inscripcionRepository.findById(id)
                .switchIfEmpty(Mono.error(new InscripcionNotFoundException("Inscripción no encontrada con ID: " + id)))
                .flatMap(inscripcionExistente -> {
                    inscripcionExistente.setNombreEstudiante(request.getNombreEstudiante());
                    inscripcionExistente.setEmailEstudiante(request.getEmailEstudiante());
                    inscripcionExistente.setTelefonoEstudiante(request.getTelefonoEstudiante());
                    inscripcionExistente.setDocumentoIdentidad(request.getDocumentoIdentidad());
                    inscripcionExistente.setObservaciones(request.getObservaciones());
                    inscripcionExistente.setFechaActualizacion(LocalDateTime.now());

                    return inscripcionRepository.save(inscripcionExistente);
                })
                .flatMap(this::mapToResponse)
                .doOnSuccess(inscripcion -> log.info("Inscripción actualizada exitosamente"));
    }

    @Override
    public Mono<Void> eliminar(Long id) {
        log.info("Eliminando inscripción con ID: {}", id);

        return inscripcionRepository.findById(id)
                .switchIfEmpty(Mono.error(new InscripcionNotFoundException("Inscripción no encontrada con ID: " + id)))
                .flatMap(inscripcionRepository::delete)
                .doOnSuccess(unused -> log.info("Inscripción eliminada exitosamente"));
    }

    @Override
    public Mono<InscripcionResponse> confirmarInscripcion(Long id) {
        log.info("Confirmando inscripción con ID: {}", id);

        return inscripcionRepository.findById(id)
                .switchIfEmpty(Mono.error(new InscripcionNotFoundException("Inscripción no encontrada con ID: " + id)))
                .flatMap(inscripcion -> {
                    inscripcion.setEstado("CONFIRMADA");
                    inscripcion.setFechaConfirmacion(LocalDateTime.now());
                    inscripcion.setFechaActualizacion(LocalDateTime.now());
                    return inscripcionRepository.save(inscripcion);
                })
                .flatMap(this::mapToResponse)
                .doOnSuccess(inscripcion -> log.info("Inscripción confirmada exitosamente"));
    }

    @Override
    public Mono<InscripcionResponse> cancelarInscripcion(Long id) {
        log.info("Cancelando inscripción con ID: {}", id);

        return inscripcionRepository.findById(id)
                .switchIfEmpty(Mono.error(new InscripcionNotFoundException("Inscripción no encontrada con ID: " + id)))
                .flatMap(inscripcion -> {
                    inscripcion.setEstado("CANCELADA");
                    inscripcion.setFechaCancelacion(LocalDateTime.now());
                    inscripcion.setFechaActualizacion(LocalDateTime.now());
                    return inscripcionRepository.save(inscripcion);
                })
                .flatMap(this::mapToResponse)
                .doOnSuccess(inscripcion -> log.info("Inscripción cancelada exitosamente"));
    }

    @Override
    public Flux<InscripcionResponse> obtenerPorCurso(Long cursoId) {
        log.info("Obteniendo inscripciones del curso ID: {}", cursoId);
        return inscripcionRepository.findByCursoId(cursoId)
                .flatMap(this::mapToResponse);
    }

    @Override
    public Flux<InscripcionResponse> obtenerPorEstado(String estado) {
        log.info("Obteniendo inscripciones con estado: {}", estado);
        return inscripcionRepository.findByEstado(estado)
                .flatMap(this::mapToResponse);
    }

    @Override
    public Flux<InscripcionResponse> obtenerPorEmail(String email) {
        log.info("Buscando inscripciones por email: {}", email);
        return inscripcionRepository.buscarPorEmail(email)
                .flatMap(this::mapToResponse);
    }

    private Mono<InscripcionResponse> mapToResponse(Inscripcion inscripcion) {
        return cursoClient.obtenerCursoPorId(inscripcion.getCursoId())
                .map(curso -> InscripcionResponse.builder()
                        .id(inscripcion.getId())
                        .cursoId(inscripcion.getCursoId())
                        .nombreCurso(curso.getNombre())
                        .nombreEstudiante(inscripcion.getNombreEstudiante())
                        .emailEstudiante(inscripcion.getEmailEstudiante())
                        .telefonoEstudiante(inscripcion.getTelefonoEstudiante())
                        .documentoIdentidad(inscripcion.getDocumentoIdentidad())
                        .estado(inscripcion.getEstado())
                        .fechaInscripcion(inscripcion.getFechaInscripcion())
                        .fechaConfirmacion(inscripcion.getFechaConfirmacion())
                        .fechaCancelacion(inscripcion.getFechaCancelacion())
                        .observaciones(inscripcion.getObservaciones())
                        .fechaCreacion(inscripcion.getFechaCreacion())
                        .fechaActualizacion(inscripcion.getFechaActualizacion())
                        .build())
                .onErrorResume(error -> {
                    log.warn("No se pudo obtener información del curso, usando datos básicos");
                    return Mono.just(InscripcionResponse.builder()
                            .id(inscripcion.getId())
                            .cursoId(inscripcion.getCursoId())
                            .nombreCurso("Curso no disponible")
                            .nombreEstudiante(inscripcion.getNombreEstudiante())
                            .emailEstudiante(inscripcion.getEmailEstudiante())
                            .telefonoEstudiante(inscripcion.getTelefonoEstudiante())
                            .documentoIdentidad(inscripcion.getDocumentoIdentidad())
                            .estado(inscripcion.getEstado())
                            .fechaInscripcion(inscripcion.getFechaInscripcion())
                            .fechaConfirmacion(inscripcion.getFechaConfirmacion())
                            .fechaCancelacion(inscripcion.getFechaCancelacion())
                            .observaciones(inscripcion.getObservaciones())
                            .fechaCreacion(inscripcion.getFechaCreacion())
                            .fechaActualizacion(inscripcion.getFechaActualizacion())
                            .build());
                });
    }
}