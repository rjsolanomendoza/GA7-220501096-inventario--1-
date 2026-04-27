package com.sena.inventario.exception;

/**
 * Excepción lanzada cuando se viola una regla de negocio.
 * Por ejemplo: SKU duplicado, stock insuficiente, etc.
 *
 * @author SENA Aprendiz
 * @version 1.0.0
 */
public class NegocioException extends RuntimeException {

    public NegocioException(String mensaje) {
        super(mensaje);
    }
}
