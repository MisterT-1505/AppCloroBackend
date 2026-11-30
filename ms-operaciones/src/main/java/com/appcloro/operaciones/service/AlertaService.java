package com.appcloro.operaciones.service;

import com.appcloro.operaciones.dto.AlertaDto;
import com.appcloro.operaciones.dto.AlertaRequest;
import com.appcloro.operaciones.entity.Alerta;
import com.appcloro.operaciones.exception.RecursoNoEncontradoException;
import com.appcloro.operaciones.repository.AlertaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
public class AlertaService {

    private final AlertaRepository alertaRepository;

    public AlertaService(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public List<AlertaDto> listarAlertas(String granja, Boolean resuelta) {
        boolean tieneGranja = granja != null && !granja.isBlank();
        List<Alerta> alertas;

        if (tieneGranja && resuelta != null) {
            alertas = alertaRepository.findByGranjaIgnoreCaseAndResueltaOrderByFechaHoraDesc(granja.trim(), resuelta);
        } else if (tieneGranja) {
            alertas = alertaRepository.findByGranjaIgnoreCaseOrderByFechaHoraDesc(granja.trim());
        } else if (resuelta != null) {
            alertas = alertaRepository.findByResueltaOrderByFechaHoraDesc(resuelta);
        } else {
            alertas = alertaRepository.findAllByOrderByFechaHoraDesc();
        }

        return alertas.stream()
                .map(AlertaDto::fromEntity)
                .toList();
    }

    public AlertaDto obtenerPorId(String id) {
        Alerta alerta = alertaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Alerta no encontrada: " + id));
        return AlertaDto.fromEntity(alerta);
    }

    public AlertaDto crearAlerta(AlertaRequest request) {
        String id = "ALT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String fechaHora = (request.getFechaHora() != null && !request.getFechaHora().isBlank())
                ? request.getFechaHora().trim()
                : LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS).toString();

        Alerta nueva = new Alerta(
                id,
                request.getPuntoId().trim(),
                request.getGranja().trim(),
                request.getGalpon().trim(),
                request.getNivelPpm(),
                request.getTipoDesviacion().trim(),
                request.getNivelGravedad().trim(),
                fechaHora,
                false
        );

        return AlertaDto.fromEntity(alertaRepository.save(nueva));
    }

    public AlertaDto resolverAlerta(String id) {
        Alerta alerta = alertaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Alerta no encontrada: " + id));
        alerta.setResuelta(true);
        return AlertaDto.fromEntity(alertaRepository.save(alerta));
    }
}