package com.ahumadamob.tiza.usuario.dto;

import com.ahumadamob.tiza.shared.Textos;
import jakarta.validation.constraints.Size;

/** Lo que no viene conserva el valor que ya tenía. */
public record UsuarioUpdateRequest(
        @Size(max = 255) String password,
        Boolean habilitado,
        Boolean admin) {

    public UsuarioUpdateRequest {
        password = Textos.limpiar(password);
    }
}
