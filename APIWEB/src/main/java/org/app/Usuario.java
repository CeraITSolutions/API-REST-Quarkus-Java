package org.app;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tac01_usuario")
public class Usuario extends PanacheEntity {

    @Column(name = "tx_login", length = 50, nullable = false, unique = true)
    @NotBlank
    public String login;

    @Column(name = "tx_password", length = 255, nullable = false)
    @NotBlank
    public String password;

    @Column(name = "tx_nombre", length = 100, nullable = false)
    @NotBlank
    public String nombre;

    @Column(name = "tx_primer_apellido", length = 100, nullable = false)
    @NotBlank
    public String primerApellido;

    @Column(name = "tx_segundo_apellido", length = 100)
    public String segundoApellido;
}
