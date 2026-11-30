package com.appcloro.operaciones.dto;

import com.appcloro.operaciones.entity.Alerta;

public class AlertaDto {

    private String id;
    private String puntoId;
    private String granja;
    private String galpon;
    private Double nivelPpm;
    private String tipoDesviacion;
    private String nivelGravedad;
    private String fechaHora;
    private boolean resuelta;

    public AlertaDto() {
    }

    public AlertaDto(String id, String puntoId, String granja, String galpon, Double nivelPpm,
                     String tipoDesviacion, String nivelGravedad, String fechaHora, boolean resuelta) {
        this.id = id;
        this.puntoId = puntoId;
        this.granja = granja;
        this.galpon = galpon;
        this.nivelPpm = nivelPpm;
        this.tipoDesviacion = tipoDesviacion;
        this.nivelGravedad = nivelGravedad;
        this.fechaHora = fechaHora;
        this.resuelta = resuelta;
    }

    public static AlertaDto fromEntity(Alerta alerta) {
        return new AlertaDto(
                alerta.getId(),
                alerta.getPuntoId(),
                alerta.getGranja(),
                alerta.getGalpon(),
                alerta.getNivelPpm(),
                alerta.getTipoDesviacion(),
                alerta.getNivelGravedad(),
                alerta.getFechaHora(),
                alerta.isResuelta()
        );
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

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

    public boolean isResuelta() { return resuelta; }
    public void setResuelta(boolean resuelta) { this.resuelta = resuelta; }
}