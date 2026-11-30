package com.appcloro.operaciones.service;

import com.appcloro.operaciones.dto.AccionCorrectivaDto;
import com.appcloro.operaciones.dto.AccionCorrectivaRequest;
import com.appcloro.operaciones.entity.AccionCorrectiva;
import com.appcloro.operaciones.exception.RecursoNoEncontradoException;
import com.appcloro.operaciones.repository.AccionCorrectivaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
public class AccionCorrectivaService {

    private final AccionCorrectivaRepository accionRepository;

    public AccionCorrectivaService(AccionCorrectivaRepository accionRepository) {
        this.accionRepository = accionRepository;
    }

    public List<AccionCorrectivaDto> listarAcciones(String puntoId, String alertaId) {
        boolean tienePunto = puntoId != null && !puntoId.isBlank();
        boolean tieneAlerta = alertaId != null && !alertaId.isBlank();
        List<AccionCorrectiva> acciones;

        if (tienePunto && tieneAlerta) {
            acciones = accionRepository.findByPuntoIdIgnoreCaseAndAlertaIdIgnoreCaseOrderByFechaHoraDesc(
                    puntoId.trim(), alertaId.trim()
            );
        } else if (tienePunto) {
            acciones = accionRepository.findByPuntoIdIgnoreCaseOrderByFechaHoraDesc(puntoId.trim());
        } else if (tieneAlerta) {
            acciones = accionRepository.findByAlertaIdIgnoreCaseOrderByFechaHoraDesc(alertaId.trim());
        } else {
            acciones = accionRepository.findAllByOrderByFechaHoraDesc();
        }

        return acciones.stream()
                .map(AccionCorrectivaDto::fromEntity)
                .toList();
    }

    public AccionCorrectivaDto obtenerPorId(String id) {
        AccionCorrectiva accion = accionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Accion correctiva no encontrada: " + id));
        return AccionCorrectivaDto.fromEntity(accion);
    }

    public AccionCorrectivaDto crearAccion(AccionCorrectivaRequest request) {
        String id = "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String fechaHora = (request.getFechaHora() != null && !request.getFechaHora().isBlank())
                ? request.getFechaHora().trim()
                : LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS).toString();

        AccionCorrectiva nueva = new AccionCorrectiva(
                id,
                request.getAlertaId().trim(),
                request.getPuntoId().trim(),
                request.getDescripcion().trim(),
                request.getResponsable().trim(),
                fechaHora,
                request.getNuevoNivelPpm(),
                request.getImagenUri(),
                false
        );

        return AccionCorrectivaDto.fromEntity(accionRepository.save(nueva));
    }

    public AccionCorrectivaDto actualizarAccion(String id, AccionCorrectivaRequest request) {
        AccionCorrectiva existente = accionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Accion correctiva no encontrada: " + id));

        existente.setAlertaId(request.getAlertaId().trim());
        existente.setPuntoId(request.getPuntoId().trim());
        existente.setDescripcion(request.getDescripcion().trim());
        existente.setResponsable(request.getResponsable().trim());
        existente.setNuevoNivelPpm(request.getNuevoNivelPpm());
        existente.setImagenUri(request.getImagenUri());

        if (request.getFechaHora() != null && !request.getFechaHora().isBlank()) {
            existente.setFechaHora(request.getFechaHora().trim());
        }

        return AccionCorrectivaDto.fromEntity(accionRepository.save(existente));
    }

    public void eliminarAccion(String id) {
        if (!accionRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Accion correctiva no encontrada: " + id);
        }
        accionRepository.deleteById(id);
    }

    public AccionCorrectivaDto validarAccion(String id) {
        AccionCorrectiva accion = accionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Accion correctiva no encontrada: " + id));
        accion.setValidadaPorSupervisor(true);
        return AccionCorrectivaDto.fromEntity(accionRepository.save(accion));
    }
}