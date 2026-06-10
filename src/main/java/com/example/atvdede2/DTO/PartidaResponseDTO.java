package com.example.atvdede2.DTO;

import java.time.LocalDate;

public record PartidaResponseDTO(

        Long id,
        LocalDate dataPartida,
        Integer quantidade,
        Long selecaoId

) {}