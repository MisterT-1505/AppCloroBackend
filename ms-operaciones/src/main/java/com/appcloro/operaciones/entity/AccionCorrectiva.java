package com.appcloro.operaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "acciones_correctivas")
public class AccionCorrectiva {

    @Id
    private String id;

    @Column(nullable = false)
    private String alertaId;

    @Column(nullable = false)
    private String puntoId;

    @Column(nullable = false, length = 1000)
    private String descripcion;

    @Column(nullable = false)
    private String responsable;

    @Column(nullable = false)
    private String fechaHora;

    @Column(nullable = false)
    private Double nuevoNivelPpm;

    @Column(length = 1000)
    private String imagenUri;

    @Column(nullable = false)
    private boolean validadaPorSupervisor;

    public AccionCorrectiva() {
    }

    public AccionCorrectiva(String id, String alertaId, String puntoId, String descripcion,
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