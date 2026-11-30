package com.appcloro.operaciones.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AlertaRequest {

    @NotBlank(message = "El puntoId es obligatorio")
    private String puntoId;

    @NotBlank(message = "La granja es obligatoria")
    private String granja;

    @NotBlank(message = "El galpón es obligatorio")
    private String galpon;

    @NotNull(message = "El nivelPpm es obligatorio")
    @DecimalMin(value = "0.0", message = "El nivelPpm no puede ser negativo")
    private Double nivelPpm;

    @NotBlank(message = "El tipoDesviacion es obligatorio")
    private String tipoDesviacion;

    @NotBlank(message = "El nivelGravedad es obligatorio")
    private String nivelGravedad;

    private String fechaHora;

    public AlertaRequest() {
    }

    public String getPuntoId() { return puntoId; }
    public void setPuntoId(String puntoId) { this.puntoId = puntoId; }

    public String getGranja() { return granja; }
    public void setGranja(String granja) { this.granja = granja; }

    public String getGalpon() { return galpon; }
    public void setGalpon(String galpon) { this.galpon = galpon; }

    public Double getNivelPpm() { return nivelPpm; }
    public void setNivelPpm(Double nivelPpm) { this.nivelPpm = nivelPpm; }

    public String getTipoDesviacion() { return tipoDesviacion; }
    public void setTipoDesviacion(String tipoDesviacion) { this.tipoDesviacion = tipoDesviacion; }

    public String getNivelGravedad() { return nivelGravedad; }
    public void setNivelGravedad(String nivelGravedad) { this.nivelGravedad = nivelGravedad; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }
}