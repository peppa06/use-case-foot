package org.example.usecasefoot.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import static io.swagger.v3.oas.annotations.media.Schema.AccessMode.READ_ONLY;

public record PlayerDto(
        @Schema(accessMode = READ_ONLY)
        Long id,
        @Schema(description = "Player name", example = "Peppa pig")
        String name,
        //here an enum can be used for position
        @Schema(description = "Player position", example = "forward")
        String position
) {}
