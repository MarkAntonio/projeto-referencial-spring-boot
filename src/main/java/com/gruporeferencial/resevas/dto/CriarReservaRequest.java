package com.gruporeferencial.resevas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CriarReservaRequest(
    @NotBlank(message = "Sala é obrigatória")
    String sala,

    @NotBlank(message = "Responsável é obrigatório")
    String responsavel,

    @NotNull(message = "Início é obrigatório")
    LocalDateTime inicio,

    @NotNull(message = "Fim é obrigatório")
    LocalDateTime fim
) {

}
