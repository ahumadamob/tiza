package com.ahumadamob.tiza.usuario;

import com.ahumadamob.tiza.shared.PageResponse;
import com.ahumadamob.tiza.shared.error.ConflictoException;
import com.ahumadamob.tiza.shared.error.NoEncontradoException;
import com.ahumadamob.tiza.usuario.dto.UsuarioCreateRequest;
import com.ahumadamob.tiza.usuario.dto.UsuarioResponse;
import com.ahumadamob.tiza.usuario.dto.UsuarioUpdateRequest;
import java.util.Optional;
import java.util.UUID;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioService(UsuarioRepository repository, UsuarioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public PageResponse<UsuarioResponse> getAll(Pageable pageable) {
        return PageResponse.of(repository.findAll(pageable).map(mapper::toResponse));
    }

    public UsuarioResponse getById(UUID id) {
        return mapper.toResponse(getEntity(id));
    }

    @Transactional
    public UsuarioResponse create(UsuarioCreateRequest request) {
        if (repository.existsByEmailIgnoreCase(request.email())) {
            throw new ConflictoException("email", "Ya existe un usuario con ese correo electrónico.");
        }
        Usuario usuario = mapper.toEntity(request);
        return mapper.toResponse(repository.save(usuario));
    }

    @Transactional
    public UsuarioResponse update(UUID id, UsuarioUpdateRequest request) {
        Usuario usuario = getEntity(id);
        mapper.updateEntity(usuario, request);
        return mapper.toResponse(usuario);
    }

    @Transactional
    public void delete(UUID id) {
        Usuario usuario = getEntity(id);
        try {
            repository.delete(usuario);
            repository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ConflictoException("El usuario está en uso y no se puede eliminar.");
        }
    }

    /** Solo para otros services. Nunca para un controller. */
    public Optional<Usuario> findEntity(UUID id) {
        return repository.findById(id);
    }

    private Usuario getEntity(UUID id) {
        return findEntity(id)
                .orElseThrow(() -> new NoEncontradoException("El usuario no existe."));
    }
}
