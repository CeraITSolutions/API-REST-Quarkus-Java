package org.app;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.app.dto.MedioContactoDTO;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MedioContactoService {

    @Inject
    MedioContactoRepository medioContactoRepository;
    @Inject
    ContactoRepository contactoRepository;
    @Inject
    TipoMedioContactoRepository tipoMedioContactoRepository;

    @Transactional
    public MedioContactoDTO crearMedioContacto(MedioContactoDTO dto) {
        MedioContacto medio = new MedioContacto();
        medio.contacto = contactoRepository.findById(dto.idContacto);
        medio.tipo = tipoMedioContactoRepository.findById(dto.idTipo);
        medio.valor = dto.valor;
        medioContactoRepository.persist(medio);
        dto.id = medio.id;
        return dto;
    }

    public MedioContactoDTO buscarPorId(Long id) {
        MedioContacto medio = medioContactoRepository.findById(id);
        return medio != null ? toDTO(medio) : null;
    }

    public List<MedioContactoDTO> listarPorContacto(Long idContacto) {
        return medioContactoRepository.findByContacto(idContacto)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<MedioContactoDTO> listarPorTipo(Long idTipo) {
        return medioContactoRepository.findByTipo(idTipo)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<MedioContactoDTO> buscarPorValor(String valor) {
        return medioContactoRepository.findByValorContaining(valor)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<MedioContactoDTO> buscarPorContactoYTipo(Long idContacto, Long idTipo) {
        return medioContactoRepository.findByContactoAndTipo(idContacto, idTipo)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public MedioContactoDTO toDTO(MedioContacto medio) {
        MedioContactoDTO dto = new MedioContactoDTO();
        dto.id = medio.id;
        dto.idContacto = medio.contacto != null ? medio.contacto.id : null;
        dto.idTipo = medio.tipo != null ? medio.tipo.id: null;
        dto.valor = medio.valor;
        return dto;
    }

    public void actualizarDesdeDTO(MedioContacto medio, MedioContactoDTO dto) {
        medio.valor = dto.valor;
        if (dto.idTipo != null) {
            medio.tipo = tipoMedioContactoRepository.findById(dto.idTipo);
        }
    }
} 