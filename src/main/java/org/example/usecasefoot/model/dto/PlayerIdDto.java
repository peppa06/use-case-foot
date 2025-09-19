package org.example.usecasefoot.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record PlayerIdDto(
        @Schema(example = "1")
        Long id
) {
}
