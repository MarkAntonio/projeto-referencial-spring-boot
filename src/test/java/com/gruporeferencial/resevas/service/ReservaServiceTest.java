package com.gruporeferencial.resevas.service;

import com.gruporeferencial.resevas.dto.CriarReservaRequest;
import com.gruporeferencial.resevas.exception.ReservaException;
import com.gruporeferencial.resevas.repository.ReservaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository repository;

    private ReservaService service;

    @BeforeEach
    void setUp() {
        service = new ReservaService(repository);
    }

    @Test
    void rejeitaReservaSobrepostaNaMesmaSala() {
        when(repository.existsBySalaAndInicioLessThanAndFimGreaterThan(
                "Sala A", em(10), em(9)
        )).thenReturn(true);

        ReservaException exception = assertThrows(
                ReservaException.class,
                () -> service.criar(new CriarReservaRequest("Sala A", "Ana", em(9), em(10)))
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatus());
        verify(repository, never()).save(any());
    }

    private static LocalDateTime em(int hora) {
        return LocalDateTime.of(2030, 1, 10, hora, 0);
    }
}
