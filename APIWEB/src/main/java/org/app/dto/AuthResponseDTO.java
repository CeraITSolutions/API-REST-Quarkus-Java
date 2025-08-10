package org.app.dto;

public class AuthResponseDTO {
    public String token;
    public String refreshToken;
    public UsuarioDTO usuario;
    public String message;
    
    public AuthResponseDTO() {}
    
    public AuthResponseDTO(String token, String refreshToken, UsuarioDTO usuario) {
        this.token = token;
        this.refreshToken = refreshToken;
        this.usuario = usuario;
    }
    
    public AuthResponseDTO(String message) {
        this.message = message;
    }
} 