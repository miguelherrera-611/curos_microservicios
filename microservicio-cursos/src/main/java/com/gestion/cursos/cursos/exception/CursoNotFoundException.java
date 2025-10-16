package com.gestion.cursos.cursos.exception;

public class CursoNotFoundException extends RuntimeException {

    public CursoNotFoundException(String message) {
        super(message);
    }
}