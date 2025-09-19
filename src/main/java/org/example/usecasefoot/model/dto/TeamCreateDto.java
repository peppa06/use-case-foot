package org.example.usecasefoot.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Set;

public record TeamCreateDto(
        @Schema(description = "Team name", example = "Real Madrid")
        String name,

        @Schema(description = "Team acronym", example = "RM")
        String acronym,

        @Schema(description = "Team budget", example = "1M")
        String budget,

        @Schema(description = "Players only by id", example = "[{\"id\":1}, {\"id\":2}]")
        Set<PlayerIdDto> players
        ) {
}
