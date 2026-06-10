package com.example.atvdede2.DTO;

import java.time.LocalDate;

public record ConvocacaoResponseDTO(

        Long id,
        LocalDate dataConvocacao,
        Integer quantidade,
        Long selecaoId

) {}