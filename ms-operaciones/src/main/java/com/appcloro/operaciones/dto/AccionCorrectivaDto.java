package com.appcloro.operaciones.dto;

import com.appcloro.operaciones.entity.AccionCorrectiva;

public class AccionCorrectivaDto {

    private String id;
    private String alertaId;
    private String puntoId;
    private String descripcion;
    private String responsable;
    private String fechaHora;
    private Double nuevoNivelPpm;
    private String imagenUri;
    private boolean validadaPorSupervisor;

    public AccionCorrectivaDto() {
    }

    public AccionCorrectivaDto(String id, String alertaId, String puntoId, String descripcion,
                               String responsable, String fechaHora, Double nuevoNivelPpm,
                               String imagenUri, boolean validadaPorSupervisor) {
        this.id = id;
        this.alertaId = alertaId;
        this.puntoId = puntoId;
        this.descripcion = descripcion;
        this.responsable = responsable;
        this.fechaHora = fechaHora;
        this.nuevoNivelPpm = nuevoNivelPpm;
        this.imagenUri = imagenUri;
        this.validadaPorSupervisor = validadaPorSupervisor;
    }

    public static AccionCorrectivaDto fromEntity(AccionCorrectiva accion) {
        return new AccionCorrectivaDto(
                accion.getId(),
                accion.getAlertaId(),
                accion.getPuntoId(),
                accion.getDescripcion(),
                accion.getResponsable(),
                accion.getFechaHora(),
                accion.getNuevoNivelPpm(),
                accion.getImagenUri(),
                accion.isValidadaPorSupervisor()
        );
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAlertaId() { return alertaId; }
    public void setAlertaId(String alertaId) { this.alertaId = alertaId; }

    public String getPuntoId() { return puntoId; }
    public void setPuntoId(String puntoId) { this.puntoId = puntoId; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }

    public Double getNuevoNivelPpm() { return nuevoNivelPpm; }
    public void setNuevoNivelPpm(Double nuevoNivelPpm) { this.nuevoNivelPpm = nuevoNivelPpm; }

    public String getImagenUri() { return imagenUri; }
    public void setImagenUri(String imagenUri) { this.imagenUri = imagenUri; }

    public boolean isValidadaPorSupervisor() { return validadaPorSupervisor; }
    public void setValidadaPorSupervisor(boolean validadaPorSupervisor) { this.validadaPorSupervisor = validadaPorSupervisor; }
}