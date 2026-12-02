package com.appcloro.operaciones.config;

import com.appcloro.operaciones.entity.Alerta;
import com.appcloro.operaciones.entity.Usuario;
import com.appcloro.operaciones.repository.AlertaRepository;
import com.appcloro.operaciones.repository.UsuarioRepository;
import com.appcloro.operaciones.util.PasswordUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final AlertaRepository alertaRepository;

    public DataInitializer(UsuarioRepository usuarioRepository, AlertaRepository alertaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.alertaRepository = alertaRepository;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            usuarioRepository.saveAll(List.of(
                    new Usuario("USR-1", "Carlos Operario", "operario@appcloro.cl",
                            PasswordUtil.hash("123456"), "OPERARIO", "Granja Melipilla"),
                    new Usuario("USR-2", "Laura Supervisor", "supervisor@appcloro.cl",
                            PasswordUtil.hash("123456"), "SUPERVISOR", "Granja Melipilla"),
                    new Usuario("USR-3", "Javier Operario", "javier@appcloro.cl",
                            PasswordUtil.hash("123456"), "OPERARIO", "Granja Paine"),
                    new Usuario("USR-4", "Marcela Jefatura", "jefatura@appcloro.cl",
                            PasswordUtil.hash("123456"), "JEFATURA", "Todas las granjas")
            ));
        }

        if (alertaRepository.count() == 0) {
            alertaRepository.saveAll(List.of(
                    new Alerta("ALT-1", "G1-P1", "Granja Melipilla", "Galpón 1", 1.65,
                            "CLORO_INSUFICIENTE", "CRITICO", "2026-11-26T08:30:00", false),
                    new Alerta("ALT-2", "G1-P3", "Granja Melipilla", "Galpón 3", 5.60,
                            "CLORO_EXCESIVO", "ADVERTENCIA", "2026-11-26T09:45:00", false),
                    new Alerta("ALT-3", "G2-P2", "Granja Paine", "Galpón 2", 2.40,
                            "CLORO_INSUFICIENTE", "ADVERTENCIA", "2026-11-26T10:15:00", true)
            ));
        }
    }
}