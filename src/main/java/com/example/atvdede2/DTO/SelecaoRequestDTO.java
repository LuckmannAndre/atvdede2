package com.example.atvdede2.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record SelecaoRequestDTO(

        @NotBlank
        String nome,

        @NotBlank
        String grupo,

        String fase,

        @NotNull
        @PositiveOrZero
        Integer golsMarcados,

        @NotNull
        @PositiveOrZero
        Integer golsSofridos,

        @NotNull
        Double valorPlantel

) {}
