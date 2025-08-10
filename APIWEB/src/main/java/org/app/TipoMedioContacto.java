package org.app;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "tac04_tipo_medio_contacto")
public class TipoMedioContacto extends PanacheEntity {
    @Column(name = "tx_nombre", length = 100, nullable = false)
    @NotBlank
    public String nombre;

    @Column(name = "tx_descripcion", length = 255)
    public String descripcion;
}
