package org.app;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "tac02_contacto")
public class Contacto extends PanacheEntity {

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    public Usuario usuario;

    @Column(name = "tx_nombre", length = 100, nullable = false)
    @NotBlank
    public String nombre;

    @Column(name = "tx_primer_apellido", length = 100, nullable = false)
    @NotBlank
    public String primerApellido;

    @Column(name = "tx_segundo_apellido", length = 100)
    public String segundoApellido;

    @Column(name = "tx_apodo", length = 20)
    public String apodo;

    @Column(name = "fh_nacimiento")
    public LocalDate fechaNacimiento;

    @OneToMany(mappedBy = "contacto", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<MedioContacto> medios;
}
