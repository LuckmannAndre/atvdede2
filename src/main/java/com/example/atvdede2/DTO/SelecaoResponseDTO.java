package com.example.atvdede2.DTO;

public record SelecaoResponseDTO(

        Long id,
        String nome,
        String grupo,
        String fase,
        Integer golsMarcados,
        Integer golsSofridos,
        Double valorPlantel,
        Integer jogadoresDisponiveis

) {}