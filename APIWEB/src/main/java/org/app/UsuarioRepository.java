package org.app;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class UsuarioRepository implements PanacheRepository<Usuario> {
    
    public Optional<Usuario> findByLogin(String login) {
        return find("login", login).firstResultOptional();
    }
    
    public List<Usuario> findByNombreContaining(String nombre) {
        return find("nombre like ?1", "%" + nombre + "%").list();
    }
    
    public List<Usuario> findByApellidos(String primerApellido, String segundoApellido) {
        if (segundoApellido != null && !segundoApellido.isEmpty()) {
            return find("primerApellido = ?1 and segundoApellido = ?2", primerApellido, segundoApellido).list();
        } else {
            return find("primerApellido = ?1", primerApellido).list();
        }
    }
    
    public boolean existsByLogin(String login) {
        return count("login", login) > 0;
    }
} 