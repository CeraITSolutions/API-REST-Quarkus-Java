package org.app;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.app.dto.UsuarioDTO;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UsuarioService {

    @Inject
    UsuarioRepository usuarioRepository;

    @Transactional
    public UsuarioDTO crearUsuario(UsuarioDTO dto, String password) {
        
        if (usuarioRepository.existsByLogin(dto.login)) {
            throw new RuntimeException("El login ya existe");
        }
        
        Usuario usuario = new Usuario();
        usuario.login = dto.login;
        usuario.nombre = dto.nombre;
        usuario.primerApellido = dto.primerApellido;
        usuario.segundoApellido = dto.segundoApellido;
        usuario.password = password;
        usuarioRepository.persist(usuario);
        dto.id = usuario.id;
        return dto;
    }

    public UsuarioDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id);
        return usuario != null ? toDTO(usuario) : null;
    }

    public UsuarioDTO buscarPorLogin(String login) {
        Optional<Usuario> usuario = usuarioRepository.findByLogin(login);
        return usuario.map(this::toDTO).orElse(null);
    }

    public List<UsuarioDTO> buscarPorNombre(String nombre) {
        return usuarioRepository.findByNombreContaining(nombre)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<UsuarioDTO> buscarPorApellidos(String primerApellido, String segundoApellido) {
        return usuarioRepository.findByApellidos(primerApellido, segundoApellido)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public boolean existePorLogin(String login) {
        return usuarioRepository.existsByLogin(login);
    }

    public List<UsuarioDTO> listarTodos() {
        return usuarioRepository.listAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public UsuarioDTO toDTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.id = usuario.id;
        dto.login = usuario.login;
        dto.nombre = usuario.nombre;
        dto.primerApellido = usuario.primerApellido;
        dto.segundoApellido = usuario.segundoApellido;
        return dto;
    }

    public void actualizarDesdeDTO(Usuario usuario, UsuarioDTO dto) {
        usuario.login = dto.login;
        usuario.nombre = dto.nombre;
        usuario.primerApellido = dto.primerApellido;
        usuario.segundoApellido = dto.segundoApellido;
    }

    public Usuario buscarEntidadPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Transactional
    public void actualizarPassword(Long id, String nuevaPassword) {
        Usuario usuario = usuarioRepository.findById(id);
        if (usuario != null) {
            usuario.password = nuevaPassword;
        }
    }

    @Transactional
    public boolean actualizarPasswordPorLogin(String login, String nuevaPassword) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByLogin(login);
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            usuario.password = nuevaPassword;
            return true;
        }
        return false;
    }
} 