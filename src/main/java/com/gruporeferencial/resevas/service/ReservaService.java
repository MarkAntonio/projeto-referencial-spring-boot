package com.gruporeferencial.resevas.service;

import com.gruporeferencial.resevas.dto.CriarReservaRequest;
import com.gruporeferencial.resevas.entity.Reserva;
import com.gruporeferencial.resevas.exception.ReservaException;
import com.gruporeferencial.resevas.repository.ReservaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ReservaService {

    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Reserva criar(CriarReservaRequest request) {
        if (!request.fim().isAfter(request.inicio())) {
            throw new ReservaException(HttpStatus.BAD_REQUEST, "Fim deve ser posterior ao início");
        }

        String sala = request.sala().trim();
        boolean conflito = repository.existsBySalaAndInicioLessThanAndFimGreaterThan(
                sala, request.fim(), request.inicio()
        );
        if (conflito) {
            String periodo = request.inicio().format(HORA) + "–" + request.fim().format(HORA);
            throw new ReservaException(
                    HttpStatus.CONFLICT,
                    sala + " já possui uma reserva que conflita com " + periodo
            );
        }

        return repository.save(new Reserva(
                sala, request.responsavel().trim(), request.inicio(), request.fim()
        ));
    }

    @Transactional(readOnly = true)
    public List<Reserva> listarPorSala(String sala) {
        if (sala == null || sala.isBlank()) {
            throw new ReservaException(HttpStatus.BAD_REQUEST, "Sala é obrigatória");
        }
        return repository.findBySalaOrderByInicioAsc(sala.trim());
    }

    @Transactional
    public void cancelar(Long id) {
        if (!repository.existsById(id)) {
            throw new ReservaException(HttpStatus.NOT_FOUND, "Reserva " + id + " não encontrada");
        }
        repository.deleteById(id);
    }
}
