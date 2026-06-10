package com.example.atvdede2.DTO;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record PartidaRequestDTO(

        @NotNull
        LocalDate dataPartida,

        @NotNull
        Integer quantidade,

        @NotNull
        Long selecaoId

) {}