package com.appcloro.operaciones.dto;

import com.appcloro.operaciones.entity.Usuario;

public class UsuarioDto {

    private String id;
    private String nombre;
    private String correo;
    private String rol;
    private String granjaAsignada;

    public UsuarioDto() {
    }

    public UsuarioDto(String id, String nombre, String correo, String rol, String granjaAsignada) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
        this.granjaAsignada = granjaAsignada;
    }

    public static UsuarioDto fromEntity(Usuario usuario) {
        return new UsuarioDto(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol(),
                usuario.getGranjaAsignada()
        );
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getGranjaAsignada() { return granjaAsignada; }
    public void setGranjaAsignada(String granjaAsignada) { this.granjaAsignada = granjaAsignada; }
}