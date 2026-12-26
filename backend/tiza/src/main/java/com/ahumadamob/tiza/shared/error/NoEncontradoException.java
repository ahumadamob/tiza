package com.ahumadamob.tiza.shared.error;

/** El registro pedido no existe, o es de otro usuario. Responde 404. */
public class NoEncontradoException extends RuntimeException {

    public NoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
