package com.ahumadamob.tiza.usuario.dto;

import java.util.UUID;

/** No lleva password: nunca sale por la API. */
public record UsuarioResponse(
        UUID id,
        String email,
        Boolean habilitado,
        Boolean admin) {
}
