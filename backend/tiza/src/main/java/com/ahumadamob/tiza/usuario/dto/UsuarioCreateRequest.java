package com.ahumadamob.tiza.usuario.dto;

import com.ahumadamob.tiza.shared.Textos;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Si habilitado o admin no vienen, toman su valor por defecto: true y false. */
public record UsuarioCreateRequest(
        @NotBlank @Size(max = 254) @Email String email,
        @Size(max = 255) String password,
        Boolean habilitado,
        Boolean admin) {

    public UsuarioCreateRequest {
        email = Textos.limpiar(email);
        password = Textos.limpiar(password);
    }
}
