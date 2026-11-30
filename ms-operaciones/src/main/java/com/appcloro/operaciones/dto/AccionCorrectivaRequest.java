package com.appcloro.operaciones.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AccionCorrectivaRequest {

    @NotBlank(message = "El alertaId es obligatorio")
    private String alertaId;

    @NotBlank(message = "El puntoId es obligatorio")
    private String puntoId;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    @NotBlank(message = "El responsable es obligatorio")
    private String responsable;

    @NotNull(message = "El nuevoNivelPpm es obligatorio")
    @DecimalMin(value = "0.0", message = "El nuevoNivelPpm no puede ser negativo")
    private Double nuevoNivelPpm;

    private String fechaHora;
    private String imagenUri;

    public AccionCorrectivaRequest() {
    }

    public String getAlertaId() { return alertaId; }
    public void setAlertaId(String alertaId) { this.alertaId = alertaId; }

    public String getPuntoId() { return puntoId; }
    public void setPuntoId(String puntoId) { this.puntoId = puntoId; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public Double getNuevoNivelPpm() { return nuevoNivelPpm; }
    public void setNuevoNivelPpm(Double nuevoNivelPpm) { this.nuevoNivelPpm = nuevoNivelPpm; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }

    public String getImagenUri() { return imagenUri; }
    public void setImagenUri(String imagenUri) { this.imagenUri = imagenUri; }
}