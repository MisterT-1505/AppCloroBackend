package com.appcloro.operaciones.controller;

import com.appcloro.operaciones.dto.AlertaDto;
import com.appcloro.operaciones.dto.AlertaRequest;
import com.appcloro.operaciones.service.AlertaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/alertas")
public class AlertaController {

    private final AlertaService alertaService;

    public AlertaController(AlertaService alertaService) {
        this.alertaService = alertaService;
    }

    @GetMapping
    public List<AlertaDto> listarAlertas(
            @RequestParam(required = false) String granja,
            @RequestParam(required = false) Boolean resuelta
    ) {
        return alertaService.listarAlertas(granja, resuelta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlertaDto> obtenerPorId(@PathVariable String id) {
        return ResponseEntity.ok(alertaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<AlertaDto> crearAlerta(@Valid @RequestBody AlertaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alertaService.crearAlerta(request));
    }

    @PatchMapping("/{id}/resolver")
    public ResponseEntity<AlertaDto> resolverAlerta(@PathVariable String id) {
        return ResponseEntity.ok(alertaService.resolverAlerta(id));
    }
}