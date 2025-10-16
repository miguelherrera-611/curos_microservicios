package com.gestion.cursos.cursos.service.impl;

import com.gestion.cursos.cursos.dto.CursoRequest;
import com.gestion.cursos.cursos.dto.CursoResponse;
import com.gestion.cursos.cursos.exception.CursoNotFoundException;
import com.gestion.cursos.cursos.model.Curso;
import com.gestion.cursos.cursos.repository.CursoRepository;
import com.gestion.cursos.cursos.service.CursoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    @Override
    public Flux<CursoResponse> obtenerTodos() {
        log.info("Obteniendo todos los cursos");
        return cursoRepository.findAll()
                .map(this::mapToResponse)
                .doOnComplete(() -> log.info("Cursos obtenidos exitosamente"));
    }

    @Override
    public Mono<CursoResponse> obtenerPorId(Long id) {
        log.info("Buscando curso con ID: {}", id);
        return cursoRepository.findById(id)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new CursoNotFoundException("Curso no encontrado con ID: " + id)))
                .doOnSuccess(curso -> log.info("Curso encontrado: {}", curso.getNombre()));
    }

    @Override
    public Mono<CursoResponse> crear(CursoRequest request) {
        log.info("Creando nuevo curso: {}", request.getNombre());

        Curso curso = Curso.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .instructor(request.getInstructor())
                .duracionHoras(request.getDuracionHoras())
                .precio(request.getPrecio())
                .cupoMaximo(request.getCupoMaximo())
                .cupoDisponible(request.getCupoMaximo())
                .fechaInicio(request.getFechaInicio())
                .fechaFin(request.getFechaFin())
                .activo(true)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();

        return cursoRepository.save(curso)
                .map(this::mapToResponse)
                .doOnSuccess(cursoCreado -> log.info("Curso creado exitosamente con ID: {}", cursoCreado.getId()));
    }

    @Override
    public Mono<CursoResponse> actualizar(Long id, CursoRequest request) {
        log.info("Actualizando curso con ID: {}", id);

        return cursoRepository.findById(id)
                .switchIfEmpty(Mono.error(new CursoNotFoundException("Curso no encontrado con ID: " + id)))
                .flatMap(cursoExistente -> {
                    cursoExistente.setNombre(request.getNombre());
                    cursoExistente.setDescripcion(request.getDescripcion());
                    cursoExistente.setInstructor(request.getInstructor());
                    cursoExistente.setDuracionHoras(request.getDuracionHoras());
                    cursoExistente.setPrecio(request.getPrecio());
                    cursoExistente.setCupoMaximo(request.getCupoMaximo());
                    cursoExistente.setFechaInicio(request.getFechaInicio());
                    cursoExistente.setFechaFin(request.getFechaFin());
                    cursoExistente.setFechaActualizacion(LocalDateTime.now());

                    return cursoRepository.save(cursoExistente);
                })
                .map(this::mapToResponse)
                .doOnSuccess(curso -> log.info("Curso actualizado exitosamente: {}", curso.getNombre()));
    }

    @Override
    public Mono<Void> eliminar(Long id) {
        log.info("Eliminando curso con ID: {}", id);

        return cursoRepository.findById(id)
                .switchIfEmpty(Mono.error(new CursoNotFoundException("Curso no encontrado con ID: " + id)))
                .flatMap(curso -> {
                    curso.setActivo(false);
                    curso.setFechaActualizacion(LocalDateTime.now());
                    return cursoRepository.save(curso);
                })
                .then()
                .doOnSuccess(unused -> log.info("Curso eliminado (desactivado) exitosamente"));
    }

    @Override
    public Flux<CursoResponse> obtenerActivos() {
        log.info("Obteniendo cursos activos");
        return cursoRepository.findByActivoTrue()
                .map(this::mapToResponse);
    }

    @Override
    public Flux<CursoResponse> obtenerDisponibles() {
        log.info("Obteniendo cursos disponibles");
        return cursoRepository.findCursosDisponibles()
                .map(this::mapToResponse);
    }

    @Override
    public Flux<CursoResponse> buscarPorInstructor(String instructor) {
        log.info("Buscando cursos del instructor: {}", instructor);
        return cursoRepository.findByInstructorContainingIgnoreCase(instructor)
                .map(this::mapToResponse);
    }

    @Override
    public Flux<CursoResponse> buscarPorNombre(String nombre) {
        log.info("Buscando cursos con nombre: {}", nombre);
        return cursoRepository.buscarPorNombre(nombre)
                .map(this::mapToResponse);
    }

    private CursoResponse mapToResponse(Curso curso) {
        return CursoResponse.builder()
                .id(curso.getId())
                .nombre(curso.getNombre())
                .descripcion(curso.getDescripcion())
                .instructor(curso.getInstructor())
                .duracionHoras(curso.getDuracionHoras())
                .precio(curso.getPrecio())
                .cupoMaximo(curso.getCupoMaximo())
                .cupoDisponible(curso.getCupoDisponible())
                .fechaInicio(curso.getFechaInicio())
                .fechaFin(curso.getFechaFin())
                .activo(curso.getActivo())
                .fechaCreacion(curso.getFechaCreacion())
                .fechaActualizacion(curso.getFechaActualizacion())
                .build();
    }
}