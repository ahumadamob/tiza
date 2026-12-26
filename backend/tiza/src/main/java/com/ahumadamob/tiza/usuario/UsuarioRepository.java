package com.ahumadamob.tiza.usuario;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

interface UsuarioRepository extends Repository<Usuario, UUID> {

    Usuario save(Usuario usuario);

    void delete(Usuario usuario);

    void flush();

    Optional<Usuario> findById(UUID id);

    Page<Usuario> findAll(Pageable pageable);

    boolean existsByEmailIgnoreCase(String email);
}
