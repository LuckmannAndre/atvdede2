package com.example.atvdede2.DTO;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ConvocacaoRequestDTO(

        @NotNull
        LocalDate dataConvocacao,

        @NotNull
        Integer quantidade,

        @NotNull
        Long selecaoId

) {}