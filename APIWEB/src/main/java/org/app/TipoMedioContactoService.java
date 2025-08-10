package org.app;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.app.dto.TipoMedioContactoDTO;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class TipoMedioContactoService {

    @Inject
    TipoMedioContactoRepository tipoMedioContactoRepository;

    public TipoMedioContactoDTO crearTipoMedioContacto(TipoMedioContactoDTO dto) {
        
        if (tipoMedioContactoRepository.existsByNombre(dto.nombre)) {
            throw new RuntimeException("El tipo de medio de contacto ya existe");
        }
        
        TipoMedioContacto tipo = new TipoMedioContacto();
        tipo.nombre = dto.nombre;
        tipo.descripcion = dto.descripcion;
        tipoMedioContactoRepository.persist(tipo);
        dto.id = tipo.id;
        return dto;
    }

    public TipoMedioContactoDTO buscarPorId(Long id) {
        TipoMedioContacto tipo = tipoMedioContactoRepository.findById(id);
        return tipo != null ? toDTO(tipo) : null;
    }

    public TipoMedioContactoDTO buscarPorNombre(String nombre) {
        Optional<TipoMedioContacto> tipo = tipoMedioContactoRepository.findByNombre(nombre);
        return tipo.map(this::toDTO).orElse(null);
    }

    public List<TipoMedioContactoDTO> buscarPorNombreContaining(String nombre) {
        return tipoMedioContactoRepository.findByNombreContaining(nombre)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<TipoMedioContactoDTO> buscarPorDescripcion(String descripcion) {
        return tipoMedioContactoRepository.findByDescripcionContaining(descripcion)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public boolean existePorNombre(String nombre) {
        return tipoMedioContactoRepository.existsByNombre(nombre);
    }

    public List<TipoMedioContactoDTO> listarTodos() {
        return tipoMedioContactoRepository.listAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public TipoMedioContactoDTO toDTO(TipoMedioContacto tipo) {
        TipoMedioContactoDTO dto = new TipoMedioContactoDTO();
        dto.id = tipo.id;
        dto.nombre = tipo.nombre;
        dto.descripcion = tipo.descripcion;
        return dto;
    }

    public void actualizarDesdeDTO(TipoMedioContacto tipo, TipoMedioContactoDTO dto) {
        tipo.nombre = dto.nombre;
        tipo.descripcion = dto.descripcion;
    }
} 