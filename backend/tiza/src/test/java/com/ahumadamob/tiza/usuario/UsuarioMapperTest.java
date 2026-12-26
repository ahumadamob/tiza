package com.ahumadamob.tiza.usuario;

import static org.assertj.core.api.Assertions.assertThat;

import com.ahumadamob.tiza.usuario.dto.UsuarioCreateRequest;
import com.ahumadamob.tiza.usuario.dto.UsuarioResponse;
import com.ahumadamob.tiza.usuario.dto.UsuarioUpdateRequest;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class UsuarioMapperTest {

    private final UsuarioMapper mapper = new UsuarioMapper();

    @Test
    void toEntity_copiaTodosLosCampos() {
        Usuario usuario = mapper.toEntity(createRequest());

        assertThat(usuario.getEmail()).isEqualTo("ana@ejemplo.com");
        assertThat(usuario.getPassword()).isEqualTo("secreta");
        assertThat(usuario.getHabilitado()).isFalse();
        assertThat(usuario.getAdmin()).isTrue();
        // Falla si se agrega un atributo a la entidad y el mapper no lo copia.
        assertThat(usuario).hasNoNullFieldsOrPropertiesExcept("id");
    }

    @Test
    void toEntity_sinHabilitadoNiAdmin_usaLosValoresPorDefecto() {
        Usuario usuario = mapper.toEntity(
                new UsuarioCreateRequest("ana@ejemplo.com", null, null, null));

        assertThat(usuario.getHabilitado()).isTrue();
        assertThat(usuario.getAdmin()).isFalse();
        assertThat(usuario.getPassword()).isNull();
    }

    @Test
    void updateEntity_copiaTodosLosCamposYNoCambiaElEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("ana@ejemplo.com");

        mapper.updateEntity(usuario, new UsuarioUpdateRequest("nueva", false, true));

        assertThat(usuario.getEmail()).isEqualTo("ana@ejemplo.com");
        assertThat(usuario.getPassword()).isEqualTo("nueva");
        assertThat(usuario.getHabilitado()).isFalse();
        assertThat(usuario.getAdmin()).isTrue();
        assertThat(usuario).hasNoNullFieldsOrPropertiesExcept("id");
    }

    @Test
    void updateEntity_loQueNoVieneConservaSuValor() {
        Usuario usuario = mapper.toEntity(createRequest());

        mapper.updateEntity(usuario, new UsuarioUpdateRequest(null, null, null));

        assertThat(usuario.getPassword()).isEqualTo("secreta");
        assertThat(usuario.getHabilitado()).isFalse();
        assertThat(usuario.getAdmin()).isTrue();
    }

    @Test
    void toResponse_copiaTodosLosCampos() {
        Usuario usuario = mapper.toEntity(createRequest());
        ReflectionTestUtils.setField(usuario, "id", UUID.randomUUID());

        UsuarioResponse response = mapper.toResponse(usuario);

        assertThat(response).isEqualTo(
                new UsuarioResponse(usuario.getId(), "ana@ejemplo.com", false, true));
        assertThat(response).hasNoNullFieldsOrProperties();
    }

    private static UsuarioCreateRequest createRequest() {
        return new UsuarioCreateRequest("ana@ejemplo.com", "secreta", false, true);
    }
}
