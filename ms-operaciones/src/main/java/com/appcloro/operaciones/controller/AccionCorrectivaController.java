package com.appcloro.operaciones.controller;

import com.appcloro.operaciones.dto.AccionCorrectivaDto;
import com.appcloro.operaciones.dto.AccionCorrectivaRequest;
import com.appcloro.operaciones.service.AccionCorrectivaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/acciones")
public class AccionCorrectivaController {

    private final AccionCorrectivaService accionService;

    public AccionCorrectivaController(AccionCorrectivaService accionService) {
        this.accionService = accionService;
    }

    @GetMapping
    public List<AccionCorrectivaDto> listarAcciones(
            @RequestParam(required = false) String puntoId,
            @RequestParam(required = false) String alertaId
    ) {
        return accionService.listarAcciones(puntoId, alertaId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccionCorrectivaDto> obtenerPorId(@PathVariable String id) {
        return ResponseEntity.ok(accionService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<AccionCorrectivaDto> crearAccion(@Valid @RequestBody AccionCorrectivaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accionService.crearAccion(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccionCorrectivaDto> actualizarAccion(
            @PathVariable String id,
            @Valid @RequestBody AccionCorrectivaRequest request
    ) {
        return ResponseEntity.ok(accionService.actualizarAccion(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAccion(@PathVariable String id) {
        accionService.eliminarAccion(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/validar")
    public ResponseEntity<AccionCorrectivaDto> validarAccion(@PathVariable String id) {
        return ResponseEntity.ok(accionService.validarAccion(id));
    }
}