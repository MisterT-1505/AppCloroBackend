package com.appcloro.operaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "alertas")
public class Alerta {

    @Id
    private String id;

    @Column(nullable = false)
    private String puntoId;

    @Column(nullable = false)
    private String granja;

    @Column(nullable = false)
    private String galpon;

    @Column(nullable = false)
    private Double nivelPpm;

    @Column(nullable = false)
    private String tipoDesviacion;

    @Column(nullable = false)
    private String nivelGravedad;

    @Column(nullable = false)
    private String fechaHora;

    @Column(nullable = false)
    private boolean resuelta;

    public Alerta() {
    }

    public Alerta(String id, String puntoId, String granja, String galpon, Double nivelPpm,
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