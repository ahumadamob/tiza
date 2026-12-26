package com.ahumadamob.tiza.usuario;

import com.ahumadamob.tiza.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.hibernate.annotations.ColumnDefault;

@Entity
@Table(name = "usuario")
public class Usuario extends BaseEntity {

    @Column(name = "email", nullable = false, unique = true, updatable = false, length = 254)
    private String email;

    @Column(name = "password", nullable = true, length = 255)
    private String password;

    @ColumnDefault("true")
    @Column(name = "habilitado", nullable = false)
    private Boolean habilitado = true;

    @ColumnDefault("false")
    @Column(name = "admin", nullable = false)
    private Boolean admin = false;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }
}
