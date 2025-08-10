package org.app;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.app.dto.AuthResponseDTO;
import org.app.dto.LoginDTO;
import org.app.dto.UsuarioDTO;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashSet;

@ApplicationScoped
public class AuthService {

    @Inject
    UsuarioRepository usuarioRepository;
    
    @Inject
    UsuarioService usuarioService;

    public AuthResponseDTO login(LoginDTO loginDTO) {
        // Buscar usuario por login
        var usuarioOpt = usuarioRepository.findByLogin(loginDTO.login);
        
        if (usuarioOpt.isEmpty()) {
            return new AuthResponseDTO("Usuario no encontrado");
        }
        
        Usuario usuario = usuarioOpt.get();
        
        
        if (!usuario.password.equals(loginDTO.password)) {
            return new AuthResponseDTO("Contraseña incorrecta");
        }
        
        
        String token = generateToken(usuario);
        String refreshToken = generateRefreshToken(usuario);
        
        
        UsuarioDTO usuarioDTO = usuarioService.toDTO(usuario);
        
        return new AuthResponseDTO(token, refreshToken, usuarioDTO);
    }
    
    public AuthResponseDTO register(UsuarioDTO usuarioDTO, String password) {
        try {
            
            if (usuarioRepository.existsByLogin(usuarioDTO.login)) {
                return new AuthResponseDTO("El usuario ya existe");
            }
            
            
            UsuarioDTO nuevoUsuario = usuarioService.crearUsuario(usuarioDTO, password);
            
            
            var usuarioOpt = usuarioRepository.findByLogin(nuevoUsuario.login);
            if (usuarioOpt.isPresent()) {
                Usuario usuario = usuarioOpt.get();
                String token = generateToken(usuario);
                String refreshToken = generateRefreshToken(usuario);
                
                return new AuthResponseDTO(token, refreshToken, nuevoUsuario);
            }
            
            return new AuthResponseDTO("Error al crear usuario");
            
        } catch (Exception e) {
            return new AuthResponseDTO("Error: " + e.getMessage());
        }
    }
    
    private String generateToken(Usuario usuario) {
        return Jwt.issuer("apiweb")
                .subject(usuario.login)
                .groups(new HashSet<>(Arrays.asList("user")))
                .claim("userId", usuario.id)
                .claim("nombre", usuario.nombre)
                .expiresIn(Duration.ofHours(24))
                .sign();
    }
    
    private String generateRefreshToken(Usuario usuario) {
        return Jwt.issuer("apiweb")
                .subject(usuario.login)
                .claim("userId", usuario.id)
                .claim("type", "refresh")
                .expiresIn(Duration.ofDays(7))
                .sign();
    }
} 