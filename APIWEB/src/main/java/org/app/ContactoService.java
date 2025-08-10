package org.app;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.app.dto.ContactoDTO;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ContactoService {

    @Inject
    ContactoRepository contactoRepository;
    @Inject
    UsuarioRepository usuarioRepository;

    
    @Transactional
    public ContactoDTO crearContacto(ContactoDTO dto) {
        Contacto contacto = new Contacto();
        contacto.nombre = dto.nombre;
        contacto.primerApellido = dto.primerApellido;
        contacto.segundoApellido = dto.segundoApellido;
        contacto.apodo = dto.apodo;
        contacto.fechaNacimiento = dto.fechaNacimiento;
        contacto.usuario = usuarioRepository.findById(dto.idUsuario);
        contactoRepository.persist(contacto);
        dto.id = contacto.id;
        return dto;
    }

    
    public ContactoDTO buscarPorId(Long id) {
        Contacto contacto = contactoRepository.findById(id);
        return contacto != null ? toDTO(contacto) : null;
    }

    
    public List<ContactoDTO> listarPorUsuario(Long idUsuario) {
        return contactoRepository.findByUsuario(idUsuario)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    
    public List<ContactoDTO> buscarPorNombre(String nombre) {
        return contactoRepository.findByNombreContaining(nombre)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    
    public List<ContactoDTO> buscarPorApellidos(String primerApellido, String segundoApellido) {
        return contactoRepository.findByApellidos(primerApellido, segundoApellido)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    
    public List<ContactoDTO> buscarPorApodo(String apodo) {
        return contactoRepository.findByApodo(apodo)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    
    public List<ContactoDTO> listarTodos() {
        return contactoRepository.listAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    
    public ContactoDTO toDTO(Contacto contacto) {
        ContactoDTO dto = new ContactoDTO();
        dto.id = contacto.id;
        dto.idUsuario = contacto.usuario != null ? contacto.usuario.id : null;
        dto.nombre = contacto.nombre;
        dto.primerApellido = contacto.primerApellido;
        dto.segundoApellido = contacto.segundoApellido;
        dto.apodo = contacto.apodo;
        dto.fechaNacimiento = contacto.fechaNacimiento;
        return dto;
    }

    
    public void actualizarDesdeDTO(Contacto contacto, ContactoDTO dto) {
        contacto.nombre = dto.nombre;
        contacto.primerApellido = dto.primerApellido;
        contacto.segundoApellido = dto.segundoApellido;
        contacto.apodo = dto.apodo;
        contacto.fechaNacimiento = dto.fechaNacimiento;
    }
} 