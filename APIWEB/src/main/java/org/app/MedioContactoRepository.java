package org.app;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class MedioContactoRepository implements PanacheRepository<MedioContacto> {
    
    public List<MedioContacto> findByContacto(Long contactoId) {
        return find("contacto.id", contactoId).list();
    }
    
    public List<MedioContacto> findByTipo(Long tipoId) {
        return find("tipo.id", tipoId).list();
    }
    
    public List<MedioContacto> findByValorContaining(String valor) {
        return find("valor like ?1", "%" + valor + "%").list();
    }
    
    public List<MedioContacto> findByContactoAndTipo(Long contactoId, Long tipoId) {
        return find("contacto.id = ?1 and tipo.id = ?2", contactoId, tipoId).list();
    }
} 