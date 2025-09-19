package org.example.usecasefoot.model.dto;

import java.util.Set;

public record TeamDto(
        Long id,
        String name,
        String acronym,
        String budget,
        Set<PlayerDto> players
) {
}
