package org.app;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TipoMedioContactoRepository implements PanacheRepository<TipoMedioContacto> {
    
    public Optional<TipoMedioContacto> findByNombre(String nombre) {
        return find("nombre", nombre).firstResultOptional();
    }
    
    public List<TipoMedioContacto> findByNombreContaining(String nombre) {
        return find("nombre like ?1", "%" + nombre + "%").list();
    }
    
    public List<TipoMedioContacto> findByDescripcionContaining(String descripcion) {
        return find("descripcion like ?1", "%" + descripcion + "%").list();
    }
    
    public boolean existsByNombre(String nombre) {
        return count("nombre", nombre) > 0;
    }
} 