package org.app;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class ContactoRepository implements PanacheRepository<Contacto> {
    
    public List<Contacto> findByUsuario(Long usuarioId) {
        return find("usuario.id", usuarioId).list();
    }
    
    public List<Contacto> findByNombreContaining(String nombre) {
        return find("nombre like ?1", "%" + nombre + "%").list();
    }
    
    public List<Contacto> findByApellidos(String primerApellido, String segundoApellido) {
        if (segundoApellido != null && !segundoApellido.isEmpty()) {
            return find("primerApellido = ?1 and segundoApellido = ?2", primerApellido, segundoApellido).list();
        } else {
            return find("primerApellido = ?1", primerApellido).list();
        }
    }
    
    public List<Contacto> findByApodo(String apodo) {
        return find("apodo", apodo).list();
    }
} 