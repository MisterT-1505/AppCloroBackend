package com.appcloro.operaciones.repository;

import com.appcloro.operaciones.entity.AccionCorrectiva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccionCorrectivaRepository extends JpaRepository<AccionCorrectiva, String> {
    List<AccionCorrectiva> findAllByOrderByFechaHoraDesc();
    List<AccionCorrectiva> findByPuntoIdIgnoreCaseOrderByFechaHoraDesc(String puntoId);
    List<AccionCorrectiva> findByAlertaIdIgnoreCaseOrderByFechaHoraDesc(String alertaId);
    List<AccionCorrectiva> findByPuntoIdIgnoreCaseAndAlertaIdIgnoreCaseOrderByFechaHoraDesc(String puntoId, String alertaId);
}