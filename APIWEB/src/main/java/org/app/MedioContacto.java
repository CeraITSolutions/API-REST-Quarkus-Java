package org.app;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "tac03_medio_contacto")
public class MedioContacto extends PanacheEntity {

    @ManyToOne
    @JoinColumn(name = "id_contacto", nullable = false)
    public Contacto contacto;

    @ManyToOne
    @JoinColumn(name = "id_tipo", nullable = false)
    public TipoMedioContacto tipo;

    @Column(name = "valor", nullable = false)
    @NotBlank
    public String valor;
}
