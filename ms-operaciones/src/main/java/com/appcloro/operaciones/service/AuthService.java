package com.appcloro.operaciones.service;

import com.appcloro.operaciones.dto.LoginRequest;
import com.appcloro.operaciones.dto.UsuarioDto;
import com.appcloro.operaciones.entity.Usuario;
import com.appcloro.operaciones.exception.CredencialesInvalidasException;
import com.appcloro.operaciones.repository.UsuarioRepository;
import com.appcloro.operaciones.util.PasswordUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioDto login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByCorreoIgnoreCase(request.getCorreo().trim())
                .orElseThrow(() -> new CredencialesInvalidasException("Correo o contraseña incorrectos"));

        if (!PasswordUtil.matches(request.getContrasena(), usuario.getContrasenaHash())) {
            throw new CredencialesInvalidasException("Correo o contraseña incorrectos");
        }

        return UsuarioDto.fromEntity(usuario);
    }

    public List<UsuarioDto> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioDto::fromEntity)
                .toList();
    }
}