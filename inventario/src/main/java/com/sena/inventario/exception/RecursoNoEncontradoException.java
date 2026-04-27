package com.sena.inventario.exception;

/**
 * Excepción lanzada cuando un recurso no existe en la base de datos.
 *
 * @author SENA Aprendiz
 * @version 1.0.0
 */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    public RecursoNoEncontradoException(String recurso, Long id) {
        super(recurso + " con ID " + id + " no fue encontrado");
    }
}
