package com.ahumadamob.tiza.usuario;

import com.ahumadamob.tiza.usuario.dto.UsuarioCreateRequest;
import com.ahumadamob.tiza.usuario.dto.UsuarioResponse;
import com.ahumadamob.tiza.usuario.dto.UsuarioUpdateRequest;
import org.springframework.stereotype.Component;

@Component
class UsuarioMapper {

    public Usuario toEntity(UsuarioCreateRequest request) {
        Usuario usuario = new Usuario();
        usuario.setEmail(request.email());
        usuario.setPassword(request.password());
        if (request.habilitado() != null) {
            usuario.setHabilitado(request.habilitado());
        }
        if (request.admin() != null) {
            usuario.setAdmin(request.admin());
        }
        return usuario;
    }

    public void updateEntity(Usuario usuario, UsuarioUpdateRequest request) {
        if (request.password() != null) {
            usuario.setPassword(request.password());
        }
        if (request.habilitado() != null) {
            usuario.setHabilitado(request.habilitado());
        }
        if (request.admin() != null) {
            usuario.setAdmin(request.admin());
        }
    }

    public UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getEmail(),
                usuario.getHabilitado(),
                usuario.getAdmin());
    }
}
