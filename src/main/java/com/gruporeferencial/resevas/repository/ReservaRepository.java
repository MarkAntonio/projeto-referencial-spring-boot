package com.gruporeferencial.resevas.repository;

import com.gruporeferencial.resevas.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    List<Reserva> findBySalaOrderByInicioAsc(String sala);

    boolean existsBySalaAndInicioLessThanAndFimGreaterThan(
            String sala,
            LocalDateTime inicioLimite,
            LocalDateTime fimLimite
    );
}
