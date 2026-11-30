package com.appcloro.operaciones.repository;

import com.appcloro.operaciones.entity.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, String> {
    List<Alerta> findAllByOrderByFechaHoraDesc();
    List<Alerta> findByGranjaIgnoreCaseOrderByFechaHoraDesc(String granja);
    List<Alerta> findByResueltaOrderByFechaHoraDesc(boolean resuelta);
    List<Alerta> findByGranjaIgnoreCaseAndResueltaOrderByFechaHoraDesc(String granja, boolean resuelta);
}